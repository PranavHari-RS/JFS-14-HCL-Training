package com.pgcrp.publicgrievancecomplaintredressalportal.repository;

import com.pgcrp.publicgrievancecomplaintredressalportal.model.Complaint;
import java.util.stream.Collectors;
import com.pgcrp.publicgrievancecomplaintredressalportal.model.ComplaintStatus;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ComplaintRepository {

    private final InMemoryRepository<Complaint, String> repository =
            new InMemoryRepository<>(Complaint::getComplaintId);

    private final Queue<Complaint> pendingComplaints =
            new ArrayDeque<>();

    public boolean saveComplaint(String complaintId, Complaint complaint) {

        if (complaintId == null || complaint == null ||
                !complaintId.equals(complaint.getComplaintId())) {
            throw new IllegalArgumentException("Invalid complaint ID");
        }

        if (repository.existsById(complaintId)) {
            return false;
        }

        repository.save(complaint);

        if (complaint.getStatus() == ComplaintStatus.REGISTERED) {
            pendingComplaints.offer(complaint);
        }
        return true;
    }

    public Collection<Complaint> getAllComplaints() {
        return Collections.unmodifiableList(repository.findAll());
    }

    public Optional<Complaint> findById(String complaintId) {
        return repository.findById(complaintId);
    }
    public boolean complaintExists(String complaintId) {
        return repository.existsById(complaintId);
    }

    public Complaint getNextPendingComplaint() {
        return pendingComplaints.peek();
    }

    public Complaint removeNextPendingComplaint() {
        return pendingComplaints.poll();
    }

    public int getComplaintCount() {
        return (int) repository.count();
    }

    public int getPendingCount() {
        return pendingComplaints.size();
    }

    public Map<String, Complaint> getSortedComplaintReport() {

        Map<String, Complaint> sorted =
                repository.findAll()
                        .stream()
                        .collect(Collectors.toMap(
                                Complaint::getComplaintId,
                                complaint -> complaint,
                                (existing, replacement) -> existing,
                                TreeMap::new
                        ));

        return Collections.unmodifiableMap(sorted);
    }

    public Complaint updateComplaint(String complaintId, Complaint complaint) {
        return repository.update(complaintId, complaint);
    }

    public boolean deleteComplaint(String complaintId) {

        boolean deleted = repository.deleteById(complaintId);

        if (deleted) {
            pendingComplaints.removeIf(
                    complaint -> complaintId.equals(complaint.getComplaintId())
            );
        }

        return deleted;
    }
}