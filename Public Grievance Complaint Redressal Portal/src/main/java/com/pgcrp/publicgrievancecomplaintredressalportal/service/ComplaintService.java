    package com.pgcrp.publicgrievancecomplaintredressalportal.service;

    import com.pgcrp.publicgrievancecomplaintredressalportal.exception.ComplaintNotFoundException;
    import com.pgcrp.publicgrievancecomplaintredressalportal.exception.InvalidComplaintException;
    import com.pgcrp.publicgrievancecomplaintredressalportal.model.Complaint;
    import com.pgcrp.publicgrievancecomplaintredressalportal.model.FieldWorker;
    import com.pgcrp.publicgrievancecomplaintredressalportal.repository.ComplaintRepository;
    import com.pgcrp.publicgrievancecomplaintredressalportal.strategy.ComplaintRoutingStrategy;
    import com.pgcrp.publicgrievancecomplaintredressalportal.repository.CitizenRepository;
    import com.pgcrp.publicgrievancecomplaintredressalportal.repository.FieldWorkerRepository;
    import com.pgcrp.publicgrievancecomplaintredressalportal.sampledata.CsvDataLoader;
    import com.pgcrp.publicgrievancecomplaintredressalportal.model.ComplaintFeedback;
    import com.pgcrp.publicgrievancecomplaintredressalportal.repository.ComplaintFeedbackRepository;
    import java.time.LocalDateTime;
    import java.util.stream.Collectors;
    import com.pgcrp.publicgrievancecomplaintredressalportal.model.ComplaintStatus;
    import java.util.Locale;
    import com.pgcrp.publicgrievancecomplaintredressalportal.model.ComplaintResponse;
    import java.time.Duration;

    import java.util.*;
    
    public class ComplaintService {

        private final WorkerAvailabilityService availabilityService = new WorkerAvailabilityService();

        private final ComplaintRepository repository = new ComplaintRepository();

        private final CitizenRepository citizenRepository = new CitizenRepository();

        private final FieldWorkerRepository fieldWorkerRepository = new FieldWorkerRepository();

        private final Map<String, FieldWorker> workerMap = new HashMap<>();

        private final List<FieldWorker> workers = new ArrayList<>();

        private int complaintCounter = 1;

        private final ComplaintFeedbackRepository feedbackRepository =
                new ComplaintFeedbackRepository();

        private long feedbackCounter = 1;

        private final NotificationTemplate notificationTemplate = new NotificationTemplate();


        public ComplaintService() {

            System.out.println("\n===== LOADING CSV SEED DATA =====");

            CsvDataLoader.loadComplaints(repository);

            CsvDataLoader.loadCitizens(citizenRepository);

            CsvDataLoader.loadFieldWorkers(fieldWorkerRepository);

            for (FieldWorker worker : fieldWorkerRepository.findAll()) {
                addWorker(worker);
            }

            complaintCounter = repository.getAllComplaints()
                    .stream()
                    .map(Complaint::getComplaintId)
                    .filter(id -> id != null && id.matches("C\\d+"))
                    .mapToInt(id -> Integer.parseInt(id.substring(1)))
                    .max()
                    .orElse(0) + 1;

            System.out.println("\n===== DATA LOADED SUCCESSFULLY =====");

            System.out.println(
                    "Total Complaints: " + repository.getComplaintCount());

            System.out.println(
                    "Total Citizens: " + citizenRepository.count());

            System.out.println(
                    "Total Field Workers: " + fieldWorkerRepository.count());
        }

        private void addWorker(FieldWorker worker) {

            workerMap.put(worker.getWorkerId(), worker);

            workers.add(worker);
        }

        public Optional<FieldWorker> findWorkerById(String workerId) {
            return Optional.ofNullable(workerMap.get(workerId));
        }

        public void displayAvailableWorkers() {

            System.out.println(
                    "\n===== PARALLEL WORKER AVAILABILITY CHECK ====="
            );

            long startTime = System.currentTimeMillis();

            List<FieldWorker> availableWorkers =
                    availabilityService.findAvailableWorkers(workers);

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

            System.out.println(
                    "Total Available Workers: " + availableWorkers.size()
            );

            System.out.println(
                    "Availability Check Time: "
                            + (endTime - startTime) + " ms"
            );
        }

        public void fileComplaint(String citizenId, String category,
                                  String description, String location) {

            Complaint.validateDescription(description);

            String complaintId = String.format("C%03d", complaintCounter);

            Complaint complaint = new Complaint();

            complaint.setComplaintId(complaintId);
            complaint.setCitizenId(citizenId);
            complaint.setCategory(category);
            complaint.setDescription(description);
            complaint.setLocation(location);
            complaint.setStatus(ComplaintStatus.REGISTERED);
            complaint.setPriority("NORMAL");
            complaint.setCreatedAt(LocalDateTime.now());

            boolean saved = repository.saveComplaint(complaintId, complaint);

            if (saved) {

                complaintCounter++;

                System.out.println("Complaint filed successfully!");
                System.out.println("Complaint ID: " + complaintId);
                System.out.println("Status: REGISTERED");

            } else {
                System.out.println("Duplicate complaint ID!");
            }
        }

        public void routeComplaint() {

            Complaint complaint = repository.getNextPendingComplaint();

            if (complaint == null) {
                System.out.println("No pending complaints.");
                return;
            }

            complaint.setStatus(ComplaintStatus.ROUTED);

            repository.removeNextPendingComplaint();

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

            FieldWorker worker = strategy.assignWorker(complaint, workers);

            if (worker == null) {

                System.out.println("No suitable field worker available.");

                return;
            }

            complaint.setAssignedWorkerId(worker.getWorkerId());
            complaint.setStatus(ComplaintStatus.ASSIGNED);

            worker.setActiveComplaintCount(
                    worker.getActiveComplaintCount() + 1);

            System.out.println("Field worker assigned successfully!");
            System.out.println("Complaint ID: " + complaintId);
            System.out.println("Worker ID: " + worker.getWorkerId());
            System.out.println("Status: ASSIGNED");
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
            return repository.complaintExists(complaintId);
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

            boolean isResolved = switch (status) {
                case RESOLVED -> true;
                case REGISTERED, ROUTED, ASSIGNED,
                     IN_PROGRESS, REOPENED -> false;
            };

            complaint.setStatus(status);

            if (isResolved) {
                complaint.setResolvedAt(LocalDateTime.now());
            } else {
                complaint.setResolvedAt(null);
            }

            System.out.println("Complaint status updated successfully!");
            System.out.println("Complaint ID: " + complaintId);
            System.out.println("New Status: " + status);
            System.out.println(notificationTemplate.complaintStatusNotification(complaint));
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

            System.out.println("\n===== SORTED COMPLAINT REPORT =====");

            repository.getSortedComplaintReport().forEach(
                    (id, complaint) -> System.out.println(complaint)
            );
        }


        public void displayPriorityReport() {

            Map<String, Integer> priorityRank = Map.of(
                    "HIGH", 1,
                    "MEDIUM", 2,
                    "NORMAL", 3,
                    "LOW", 4
            );

            List<Complaint> complaints =
                    repository.getAllComplaints().stream()
                            .sorted((c1, c2) -> {

                                String p1 = c1.getPriority();
                                String p2 = c2.getPriority();

                                int rank1 = p1 == null ? 4 :
                                        priorityRank.getOrDefault(
                                                p1.toUpperCase(), 5);

                                int rank2 = p2 == null ? 4 :
                                        priorityRank.getOrDefault(
                                                p2.toUpperCase(), 5);

                                int result = Integer.compare(rank1, rank2);

                                if (result != 0) {
                                    return result;
                                }

                                return c1.getComplaintId()
                                        .compareTo(c2.getComplaintId());
                            })
                            .toList();

            System.out.println("\n===== PRIORITY SORTED REPORT =====");

            complaints.forEach(System.out::println);
        }


        public void displayStatusReport() {

            List<Complaint> complaints =
                    repository.getAllComplaints().stream()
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

            if (!feedbackRepository.findByComplaintId(complaintId).isEmpty()) {
                throw new InvalidComplaintException(
                        "Feedback has already been submitted for this complaint."
                );
            }

            ComplaintFeedback feedback = new ComplaintFeedback(
                    complaintId,
                    complaint.getCitizenId(),
                    rating,
                    comments
            );

            feedback.setId(feedbackCounter++);

            feedbackRepository.save(feedback);

            complaint.setRating(rating);

            System.out.println("Feedback submitted successfully!");
            System.out.println("Complaint ID: " + complaintId);
            System.out.println("Rating: " + rating);
            System.out.println("Feedback: " + comments);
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

            System.out.println("Complaint reopened successfully!");
            System.out.println("Complaint ID: " + complaintId);
            System.out.println("Reason: " + reason);
            System.out.println("New Status: REOPENED");
        }


        public void viewSLACompliance() {

            List<Complaint> complaints =
                    repository.getAllComplaints().stream()
                            .toList();

            if (complaints.isEmpty()) {
                System.out.println("No complaints available.");
                return;
            }

            LocalDateTime now = LocalDateTime.now();

            // Separate complaints with available SLA data
            Map<Boolean, List<Complaint>> slaPartitions =
                    complaints.stream()
                            .filter(complaint ->
                                    complaint.getCreatedAt() != null)
                            .collect(Collectors.partitioningBy(
                                    complaint ->
                                            isSlaCompliant(complaint, now)
                            ));

            // Count complaints with unavailable data
            long unavailable = complaints.stream()
                    .filter(complaint ->
                            complaint.getCreatedAt() == null)
                    .count();

            System.out.println("\n===== SLA COMPLIANCE REPORT =====");

            // Display individual complaint SLA details
            complaints.stream().forEach(complaint -> {

                System.out.println("\nComplaint ID: "
                        + complaint.getComplaintId());

                if (complaint.getCreatedAt() == null) {
                    System.out.println("SLA Status: DATA UNAVAILABLE");
                    return;
                }

                LocalDateTime deadline =
                        complaint.getCreatedAt().plusHours(48);

                System.out.println("Category: "
                        + complaint.getCategory());

                System.out.println("Status: "
                        + complaint.getStatus());

                System.out.println("SLA Deadline: " + deadline);

                if (isSlaCompliant(complaint, now)) {
                    System.out.println("SLA Status: COMPLIANT");
                } else {
                    System.out.println("SLA Status: BREACHED");
                }
            });

            // Get counts from the partitioned results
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

        // Helper method to check SLA compliance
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
    }