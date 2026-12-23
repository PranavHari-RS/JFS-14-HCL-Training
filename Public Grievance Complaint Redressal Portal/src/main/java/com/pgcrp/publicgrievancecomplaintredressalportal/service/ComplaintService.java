
package com.pgcrp.publicgrievancecomplaintredressalportal.service;

import com.pgcrp.publicgrievancecomplaintredressalportal.exception.ComplaintNotFoundException;
import com.pgcrp.publicgrievancecomplaintredressalportal.exception.InvalidComplaintException;
import com.pgcrp.publicgrievancecomplaintredressalportal.model.Complaint;
import com.pgcrp.publicgrievancecomplaintredressalportal.model.FieldWorker;
import com.pgcrp.publicgrievancecomplaintredressalportal.model.ComplaintStatus;
import com.pgcrp.publicgrievancecomplaintredressalportal.model.ComplaintFeedback;
import com.pgcrp.publicgrievancecomplaintredressalportal.model.ComplaintResponse;
import com.pgcrp.publicgrievancecomplaintredressalportal.repository.ComplaintRepository;
import com.pgcrp.publicgrievancecomplaintredressalportal.repository.CitizenRepository;
import com.pgcrp.publicgrievancecomplaintredressalportal.repository.FieldWorkerRepository;
import com.pgcrp.publicgrievancecomplaintredressalportal.repository.ComplaintFeedbackRepository;
import com.pgcrp.publicgrievancecomplaintredressalportal.sampledata.CsvDataLoader;
import com.pgcrp.publicgrievancecomplaintredressalportal.strategy.ComplaintRoutingStrategy;
import com.pgcrp.publicgrievancecomplaintredressalportal.comparator.ComplaintPriorityComparator;
import com.pgcrp.publicgrievancecomplaintredressalportal.model.Citizen;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
@Transactional
public class ComplaintService {

    private final WorkerAvailabilityService availabilityService;
    private final ComplaintRepository repository;
    private final CitizenRepository citizenRepository;
    private final FieldWorkerRepository fieldWorkerRepository;
    private final ComplaintFeedbackRepository feedbackRepository;
    private final NotificationTemplate notificationTemplate;

    //private final List<FieldWorker> workers = new ArrayList<>();

    private int complaintCounter = 1;

    public ComplaintService(
            WorkerAvailabilityService availabilityService,
            ComplaintRepository repository,
            CitizenRepository citizenRepository,
            FieldWorkerRepository fieldWorkerRepository,
            ComplaintFeedbackRepository feedbackRepository,
            NotificationTemplate notificationTemplate) {

        this.availabilityService = availabilityService;
        this.repository = repository;
        this.citizenRepository = citizenRepository;
        this.fieldWorkerRepository = fieldWorkerRepository;
        this.feedbackRepository = feedbackRepository;
        this.notificationTemplate = notificationTemplate;

        System.out.println("\n===== LOADING SEED DATA =====");

        CsvDataLoader.loadCitizens(citizenRepository);
        CsvDataLoader.loadFieldWorkers(fieldWorkerRepository);

        //workers.addAll(fieldWorkerRepository.findAll());

        complaintCounter = repository.findAll()
                .stream()
                .map(Complaint::getComplaintId)
                .filter(id -> id != null && id.matches("C\\d+"))
                .mapToInt(id -> Integer.parseInt(id.substring(1)))
                .max()
                .orElse(0) + 1;

        System.out.println("\n===== DATA LOADED SUCCESSFULLY =====");
        System.out.println("Total Complaints: " + repository.count());
        System.out.println("Total Citizens: " + citizenRepository.count());
        System.out.println("Total Field Workers: " + fieldWorkerRepository.count());
    }

    public void displayAvailableWorkers() {

        System.out.println("\n===== PARALLEL WORKER AVAILABILITY CHECK =====");

        long startTime = System.currentTimeMillis();

        List<FieldWorker> allWorkers = fieldWorkerRepository.findAll();

        List<FieldWorker> availableWorkers =
                availabilityService.findAvailableWorkers(allWorkers);

        long endTime = System.currentTimeMillis();

        if (availableWorkers.isEmpty()) {
            System.out.println("No available field workers.");
            return;
        }

        System.out.println("\n===== AVAILABLE FIELD WORKERS =====");

        availableWorkers.forEach(worker -> {
            System.out.println("Worker ID: " + worker.getWorkerId());
            System.out.println("Name: " + worker.getName());
            System.out.println("Department: " + worker.getDepartment());
            System.out.println("Active Complaints: "
                    + worker.getActiveComplaintCount());
            System.out.println("------------------------------");
        });

        System.out.println("Total Available Workers: " + availableWorkers.size());

        System.out.println("Availability Check Time: "
                + (endTime - startTime) + " ms");
    }

    public void fileComplaint(String citizenId, String category,
                              String description, String location) {

        fileComplaint(citizenId, category, description, location, "MEDIUM");
    }

    public Complaint fileComplaint(String citizenId, String category,
                                   String description, String location,
                                   String priority) {

        Complaint.validateDescription(description);

        if (citizenId == null || citizenId.isBlank()
                || category == null || category.isBlank()
                || location == null || location.isBlank()) {

            throw new InvalidComplaintException(
                    "Citizen ID, category and location are required.");
        }

        String normalizedPriority = normalizePriority(priority);

        String complaintId = String.format("C%03d", complaintCounter);

        Citizen citizen = citizenRepository.findById(citizenId)
                .orElseThrow(() -> new InvalidComplaintException(
                        "Citizen not found: " + citizenId
                ));

        Complaint complaint = new Complaint();

        complaint.setComplaintId(complaintId);
        complaint.setCitizen(citizen);
        complaint.setCategory(category);
        complaint.setDescription(description);
        complaint.setLocation(location);
        complaint.setStatus(ComplaintStatus.REGISTERED);
        complaint.setPriority(normalizedPriority);
        complaint.setCreatedAt(LocalDateTime.now());

        Complaint savedComplaint = repository.save(complaint);

        complaintCounter++;

        return savedComplaint;
    }

    private String normalizePriority(String priority) {

        if (priority == null || priority.isBlank()) {
            return "MEDIUM";
        }

        String normalized = priority.trim().toUpperCase(Locale.ROOT);

        if (!Set.of("LOW", "MEDIUM", "HIGH").contains(normalized)) {
            throw new InvalidComplaintException(
                    "Priority must be LOW, MEDIUM or HIGH.");
        }

        return normalized;
    }

    public void routeComplaint() {

        Complaint complaint = repository.findFirstByStatusOrderByCreatedAtAsc(
                ComplaintStatus.REGISTERED
        ).orElse(null);

        if (complaint == null) {
            System.out.println("No pending complaints.");
            return;
        }

        complaint.setStatus(ComplaintStatus.ROUTED);
        repository.save(complaint);

        System.out.println("Complaint routed successfully!");
        System.out.println("Complaint ID: " + complaint.getComplaintId());
        System.out.println("Category: " + complaint.getCategory());
        System.out.println("Status: " + complaint.getStatus());
    }

    public void assignFieldWorker(String complaintId,
                                  ComplaintRoutingStrategy strategy) {

        Complaint complaint = getComplaintOrThrow(complaintId);

        if (complaint.getStatus() != ComplaintStatus.ROUTED) {
            System.out.println(
                    "Complaint must be routed before assignment.");
            return;
        }

        List<FieldWorker> allWorkers = fieldWorkerRepository.findAll();

        FieldWorker worker = strategy.assignWorker(complaint, allWorkers);

        if (worker == null) {
            System.out.println("No suitable field worker available.");
            return;
        }

        if (!worker.isAvailable()
                || worker.getActiveComplaintCount() >= 5) {
            System.out.println("Selected worker is not available for assignment.");
            return;
        }

        FieldWorker managedWorker = fieldWorkerRepository
                .findById(worker.getWorkerId())
                .orElseThrow(() -> new InvalidComplaintException(
                        "Field worker not found: " + worker.getWorkerId()
                ));

        complaint.setAssignedWorker(managedWorker);
        complaint.setStatus(ComplaintStatus.ASSIGNED);

        managedWorker.setActiveComplaintCount(
                managedWorker.getActiveComplaintCount() + 1
        );

        fieldWorkerRepository.save(managedWorker);
        repository.save(complaint);

        System.out.println("Field worker assigned successfully!");
        System.out.println("Complaint ID: " + complaintId);
        System.out.println("Worker ID: " + managedWorker.getWorkerId());
        System.out.println("Status: ASSIGNED");
    }

    public Complaint getComplaintById(String complaintId) {
        return getComplaintOrThrow(complaintId);
    }

    public Complaint updateComplaint(
            String complaintId,
            String description,
            String location,
            String priority) {

        Complaint complaint = getComplaintOrThrow(complaintId);

        Complaint.validateDescription(description);

        if (location == null || location.isBlank()) {
            throw new InvalidComplaintException(
                    "Complaint location cannot be empty.");
        }

        complaint.setDescription(description);
        complaint.setLocation(location);
        complaint.setPriority(normalizePriority(priority));

        return repository.save(complaint);
    }

    public Complaint patchComplaint(
            String complaintId,
            String description,
            String location,
            String priority) {

        Complaint complaint = getComplaintOrThrow(complaintId);

        if (description != null) {
            Complaint.validateDescription(description);
            complaint.setDescription(description);
        }

        if (location != null) {
            if (location.isBlank()) {
                throw new InvalidComplaintException(
                        "Complaint location cannot be empty.");
            }
            complaint.setLocation(location);
        }

        if (priority != null) {
            complaint.setPriority(normalizePriority(priority));
        }

        return repository.save(complaint);
    }

    public Collection<Complaint> getAllComplaints() {
        return repository.findAll();
    }

    public Page<Complaint> getComplaintsPaginated(
            int page,
            int size,
            String sortBy,
            String direction) {

        if (page < 0) {
            throw new IllegalArgumentException(
                    "Page number cannot be negative.");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page size must be between 1 and 100.");
        }

        Set<String> allowedFields = Set.of(
                "complaintId",
                "createdAt",
                "updatedAt",
                "category",
                "priority",
                "status"
        );

        if (sortBy == null || !allowedFields.contains(sortBy)) {
            throw new IllegalArgumentException(
                    "Invalid sorting field.");
        }

        Sort.Direction sortDirection;

        try {
            sortDirection = Sort.Direction.fromString(direction);
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new IllegalArgumentException(
                    "Direction must be ASC or DESC.");
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy)
        );

        return repository.findAll(pageable);
    }

    private Complaint getComplaintOrThrow(String complaintId) {

        return repository.findById(complaintId)
                .orElseThrow(() ->
                        new ComplaintNotFoundException(
                                "Complaint not found: " + complaintId
                        )
                );
    }

    public boolean complaintExists(String complaintId) {
        return repository.existsById(complaintId);
    }

    public void updateComplaintStatus(String complaintId, String newStatus) {

        Complaint complaint = getComplaintOrThrow(complaintId);

        if (newStatus == null || newStatus.isBlank()) {
            throw new InvalidComplaintException(
                    "Complaint status cannot be empty.");
        }

        ComplaintStatus status;

        try {
            status = ComplaintStatus.valueOf(
                    newStatus.trim().toUpperCase(Locale.ROOT)
            );
        } catch (IllegalArgumentException e) {
            throw new InvalidComplaintException(
                    "Invalid complaint status: " + newStatus);
        }

        boolean wasResolved =
                complaint.getStatus() == ComplaintStatus.RESOLVED;

        boolean isResolved =
                status == ComplaintStatus.RESOLVED;

        complaint.setStatus(status);

        if (isResolved && !wasResolved) {

            complaint.setResolvedAt(LocalDateTime.now());

            FieldWorker assignedWorker = complaint.getAssignedWorker();

            if (assignedWorker != null) {
                assignedWorker.setActiveComplaintCount(
                        Math.max(0, assignedWorker.getActiveComplaintCount() - 1)
                );

                fieldWorkerRepository.save(assignedWorker);
            }

        } else if (!isResolved) {
            complaint.setResolvedAt(null);
        }

        repository.save(complaint);

        System.out.println("Complaint status updated successfully!");
        System.out.println("Complaint ID: " + complaintId);
        System.out.println("New Status: " + status);
        System.out.println(
                notificationTemplate.complaintStatusNotification(complaint));
    }

    public void escalateComplaint(String complaintId) {

        Complaint complaint = getComplaintOrThrow(complaintId);

        if (complaint.isEscalated()) {
            System.out.println("Complaint is already escalated.");
            return;
        }

        if (complaint.getStatus() == ComplaintStatus.RESOLVED) {
            System.out.println("Resolved complaints cannot be escalated.");
            return;
        }

        complaint.setEscalated(true);
        complaint.setPriority("HIGH");

        repository.save(complaint);

        System.out.println("Complaint escalated successfully!");
        System.out.println("Complaint ID: " + complaintId);
        System.out.println("Priority: HIGH");
    }

    public void trackComplaint(String complaintId) {

        Complaint complaint = getComplaintOrThrow(complaintId);

        System.out.println("\n===== COMPLAINT DETAILS =====");

        System.out.println("Complaint ID: " + complaint.getComplaintId());
        System.out.println("Citizen ID: " + complaint.getCitizenId());
        System.out.println("Category: " + complaint.getCategory());
        System.out.println("Description: " + complaint.getDescription());
        System.out.println("Location: " + complaint.getLocation());
        System.out.println("Status: " + complaint.getStatus());
        System.out.println("Priority: " + complaint.getPriority());
        System.out.println("Assigned Worker: " + complaint.getAssignedWorkerId());
        System.out.println("Escalated: " + complaint.isEscalated());
    }

    public void displaySortedReport() {

        repository.findAll()
                .stream()
                .sorted(Comparator.comparing(Complaint::getComplaintId))
                .forEach(System.out::println);
    }

    public void displayPriorityReport() {

        List<Complaint> complaints = repository.findAll()
                .stream()
                .sorted(new ComplaintPriorityComparator())
                .toList();

        System.out.println("\n===== PRIORITY SORTED REPORT =====");

        complaints.forEach(System.out::println);
    }

    public void displayStatusReport() {

        List<Complaint> complaints = repository.findAll()
                .stream()
                .sorted((c1, c2) -> {

                    int result = c1.getStatus().compareTo(c2.getStatus());

                    if (result != 0) {
                        return result;
                    }

                    return c1.getComplaintId()
                            .compareTo(c2.getComplaintId());
                })
                .toList();

        System.out.println("\n===== STATUS SORTED REPORT =====");

        complaints.forEach(System.out::println);
    }

    public void rateComplaint(String complaintId, int rating, String comments) {

        Complaint complaint = getComplaintOrThrow(complaintId);

        if (complaint.getStatus() != ComplaintStatus.RESOLVED) {
            throw new InvalidComplaintException(
                    "Only resolved complaints can be rated."
            );
        }

        if (rating < 1 || rating > 5) {
            throw new InvalidComplaintException(
                    "Rating must be between 1 and 5."
            );
        }

        if (comments == null || comments.isBlank()) {
            throw new InvalidComplaintException(
                    "Feedback comments cannot be empty."
            );
        }

        if (!feedbackRepository.findByComplaint_ComplaintId(complaintId).isEmpty()) {
            throw new InvalidComplaintException(
                    "Feedback has already been submitted for this complaint."
            );
        }

        ComplaintFeedback feedback = new ComplaintFeedback();

        feedback.setComplaint(complaint);
        feedback.setCitizen(complaint.getCitizen());
        feedback.setRating(rating);
        feedback.setFeedbackComments(comments);

        feedbackRepository.save(feedback);

        complaint.setRating(rating);
        repository.save(complaint);

        System.out.println("Feedback submitted successfully!");
        System.out.println("Complaint ID: " + complaintId);
        System.out.println("Rating: " + rating);
        System.out.println("Feedback: " + comments);
    }

    public List<ComplaintFeedback> getComplaintFeedback(String complaintId) {

        getComplaintOrThrow(complaintId);

        return feedbackRepository.findByComplaint_ComplaintId(complaintId);
    }

    public void reopenComplaint(String complaintId, String reason) {

        Complaint complaint = getComplaintOrThrow(complaintId);

        if (complaint.getStatus() != ComplaintStatus.RESOLVED) {
            throw new InvalidComplaintException(
                    "Only resolved complaints can be reopened."
            );
        }

        if (complaint.isReopened()) {
            throw new InvalidComplaintException(
                    "Complaint can be reopened only once."
            );
        }

        if (reason == null || reason.isBlank()) {
            throw new InvalidComplaintException(
                    "Reopening reason cannot be empty."
            );
        }

        complaint.setStatus(ComplaintStatus.REOPENED);
        complaint.setReopened(true);
        complaint.setResolvedAt(null);

        FieldWorker assignedWorker = complaint.getAssignedWorker();

        if (assignedWorker != null) {
            assignedWorker.setActiveComplaintCount(
                    assignedWorker.getActiveComplaintCount() + 1
            );

            fieldWorkerRepository.save(assignedWorker);
        }

        repository.save(complaint);

        System.out.println("Complaint reopened successfully!");
        System.out.println("Complaint ID: " + complaintId);
        System.out.println("Reason: " + reason);
        System.out.println("New Status: REOPENED");
    }

    public void viewSLACompliance() {

        List<Complaint> complaints = repository.findAll();

        if (complaints.isEmpty()) {
            System.out.println("No complaints available.");
            return;
        }

        LocalDateTime now = LocalDateTime.now();

        Map<Boolean, List<Complaint>> slaPartitions =
                complaints.stream()
                        .filter(complaint -> complaint.getCreatedAt() != null)
                        .collect(Collectors.partitioningBy(
                                complaint -> isSlaCompliant(complaint, now)
                        ));

        long unavailable = complaints.stream()
                .filter(complaint -> complaint.getCreatedAt() == null)
                .count();

        System.out.println("\n===== SLA COMPLIANCE REPORT =====");

        complaints.forEach(complaint -> {

            System.out.println("\nComplaint ID: "
                    + complaint.getComplaintId());

            if (complaint.getCreatedAt() == null) {
                System.out.println("SLA Status: DATA UNAVAILABLE");
                return;
            }

            LocalDateTime deadline =
                    complaint.getCreatedAt().plusHours(48);

            System.out.println("Category: " + complaint.getCategory());
            System.out.println("Status: " + complaint.getStatus());
            System.out.println("SLA Deadline: " + deadline);

            if (isSlaCompliant(complaint, now)) {
                System.out.println("SLA Status: COMPLIANT");
            } else {
                System.out.println("SLA Status: BREACHED");
            }
        });

        long compliant = slaPartitions.get(true).size();
        long breached = slaPartitions.get(false).size();

        int evaluated = (int) (compliant + breached);

        double complianceRate = evaluated == 0
                ? 0
                : (compliant * 100.0) / evaluated;

        System.out.println("\n===== SLA SUMMARY =====");

        System.out.println("Total Complaints: " + complaints.size());
        System.out.println("SLA Compliant: " + compliant);
        System.out.println("SLA Breached: " + breached);
        System.out.println("Data Unavailable: " + unavailable);

        System.out.printf("SLA Compliance Rate: %.2f%%%n",
                complianceRate);
    }

    private boolean isSlaCompliant(
            Complaint complaint, LocalDateTime now) {

        LocalDateTime deadline =
                complaint.getCreatedAt().plusHours(48);

        LocalDateTime comparisonTime =
                complaint.getResolvedAt() != null
                        ? complaint.getResolvedAt()
                        : now;

        return !comparisonTime.isAfter(deadline);
    }

    public ComplaintResponse getComplaintResponse(String complaintId) {

        Complaint complaint = getComplaintOrThrow(complaintId);

        return new ComplaintResponse(
                complaint.getComplaintId(),
                complaint.getCategory(),
                complaint.getLocation(),
                complaint.getStatus(),
                complaint.getAssignedWorkerId()
        );
    }

    public void deleteComplaint(String complaintId) {

        getComplaintOrThrow(complaintId);
        repository.deleteById(complaintId);
    }
}
