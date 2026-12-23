
package com.pgcrp.publicgrievancecomplaintredressalportal.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "field_workers")
public class FieldWorker extends User {

    @Id
    @Column(name = "worker_id", length = 20, nullable = false)
    private String workerId;

    @Column(name = "department", length = 100, nullable = false)
    private String department;

    @Column(name = "phone_number", length = 15)
    private String phoneNumber;

    @Column(name = "available")
    private boolean available;

    @Column(name = "active_complaint_count")
    private int activeComplaintCount;

    protected FieldWorker() {
        super();
    }

    public FieldWorker(String name, String email) {
        super(name, email, "FIELD_WORKER");
    }

    public FieldWorker(String workerId, String name, String email,
                       String department, String phoneNumber, boolean available) {
        super(name, email, "FIELD_WORKER");
        this.workerId = workerId;
        this.department = department;
        this.phoneNumber = phoneNumber;
        this.available = available;
        this.activeComplaintCount = 0;
    }

    public String getWorkerId() {
        return workerId;
    }

    public void setWorkerId(String workerId) {
        this.workerId = workerId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getActiveComplaintCount() {
        return activeComplaintCount;
    }

    public void setActiveComplaintCount(int activeComplaintCount) {
        this.activeComplaintCount = activeComplaintCount;
    }

    @Override
    public void displayResponsibilities() {
        System.out.println("Can handle and resolve assigned complaints.");
    }

    @Override
    public String toString() {
        return "FieldWorker{" +
                "workerId='" + workerId + '\'' +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", available=" + available +
                ", activeComplaintCount=" + activeComplaintCount +
                '}';
    }
}
