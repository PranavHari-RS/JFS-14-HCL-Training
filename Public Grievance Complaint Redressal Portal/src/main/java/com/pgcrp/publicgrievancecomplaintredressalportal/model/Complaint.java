
package com.pgcrp.publicgrievancecomplaintredressalportal.model;

import com.pgcrp.publicgrievancecomplaintredressalportal.common.BaseEntity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "complaints")
public class Complaint extends BaseEntity {

    @Id
    @Column(name = "complaint_id", length = 20, nullable = false)
    private String complaintId;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "citizen_id", nullable = false)
    private Citizen citizen;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_worker_id")
    private FieldWorker assignedWorker;

    // Temporary compatibility fields for existing service code.
    @Transient
    private String citizenId;

    @Transient
    private String assignedWorkerId;

    @Column(name = "category", length = 50, nullable = false)
    private String category;

    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "location", length = 255, nullable = false)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30, nullable = false)
    private ComplaintStatus status;

    @Column(name = "priority", length = 20, nullable = false)
    private String priority;

    @Column(name = "escalated")
    private boolean escalated;

    @Column(name = "rating")
    private int rating;

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;

    @Column(name = "reopened")
    private boolean reopened;

    public Complaint() {
    }

    public Complaint(String complaintId, String citizenId, String category,
                     String description, String location, ComplaintStatus status,
                     String priority, String assignedWorkerId) {

        this.complaintId = complaintId;
        this.citizenId = citizenId;
        this.assignedWorkerId = assignedWorkerId;
        this.category = category;
        this.description = validateDescription(description);
        this.location = location;
        this.status = status;
        this.priority = priority;
        this.escalated = false;
        this.rating = 0;
        this.reopened = false;
    }

    public Complaint(String complaintId, String citizenId, String category,
                     String description, String location, ComplaintStatus status,
                     String priority, String assignedWorkerId,
                     boolean escalated, int rating) {

        this(complaintId, citizenId, category, description, location,
                status, priority, assignedWorkerId);

        this.escalated = escalated;
        this.rating = rating;
    }

    public static String validateDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be empty.");
        }

        if (description.length() < 10) {
            throw new IllegalArgumentException(
                    "Description must be at least 10 characters long."
            );
        }

        return description;
    }

    public String getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(String complaintId) {
        this.complaintId = complaintId;
    }

    public Citizen getCitizen() {
        return citizen;
    }

    public void setCitizen(Citizen citizen) {
        this.citizen = citizen;
        this.citizenId = citizen != null ? citizen.getCitizenId() : null;
    }

    public String getCitizenId() {
        return citizen != null ? citizen.getCitizenId() : citizenId;
    }

    public void setCitizenId(String citizenId) {
        this.citizenId = citizenId;
    }

    public FieldWorker getAssignedWorker() {
        return assignedWorker;
    }

    public void setAssignedWorker(FieldWorker assignedWorker) {
        this.assignedWorker = assignedWorker;
        this.assignedWorkerId =
                assignedWorker != null ? assignedWorker.getWorkerId() : null;
    }

    public String getAssignedWorkerId() {
        return assignedWorker != null
                ? assignedWorker.getWorkerId() : assignedWorkerId;
    }

    public void setAssignedWorkerId(String assignedWorkerId) {
        this.assignedWorkerId = assignedWorkerId;
        if (assignedWorkerId == null) {
            this.assignedWorker = null;
        }
    }

    public Long getVersion() {
        return version;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = validateDescription(description);
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public ComplaintStatus getStatus() {
        return status;
    }

    public void setStatus(ComplaintStatus status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public boolean isEscalated() {
        return escalated;
    }

    public void setEscalated(boolean escalated) {
        this.escalated = escalated;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }

    public boolean isReopened() {
        return reopened;
    }

    public void setReopened(boolean reopened) {
        this.reopened = reopened;
    }

    @Override
    public String toString() {
        return "Complaint{" +
                "complaintId='" + complaintId + '\'' +
                ", citizenId='" + getCitizenId() + '\'' +
                ", category='" + category + '\'' +
                ", description='" + description + '\'' +
                ", location='" + location + '\'' +
                ", status=" + status +
                ", priority='" + priority + '\'' +
                ", assignedWorkerId='" + getAssignedWorkerId() + '\'' +
                ", escalated=" + escalated +
                ", rating=" + rating +
                ", resolvedAt=" + resolvedAt +
                ", reopened=" + reopened +
                '}';
    }
}
