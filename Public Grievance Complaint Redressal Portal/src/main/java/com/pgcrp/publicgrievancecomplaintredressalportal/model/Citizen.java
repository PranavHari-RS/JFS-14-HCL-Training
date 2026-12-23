
package com.pgcrp.publicgrievancecomplaintredressalportal.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "citizens")
public class Citizen extends User {

    @Id
    @Column(name = "citizen_id", length = 20, nullable = false)
    private String citizenId;

    @Column(name = "phone_number", length = 15)
    private String phoneNumber;

    @Column(name = "address", length = 255)
    private String address;

    protected Citizen() {
        super();
    }

    public Citizen(String name, String email) {
        super(name, email, "CITIZEN");
    }

    public Citizen(String citizenId, String name, String email,
                   String phoneNumber, String address) {
        super(name, email, "CITIZEN");
        this.citizenId = citizenId;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public String getCitizenId() {
        return citizenId;
    }

    public void setCitizenId(String citizenId) {
        this.citizenId = citizenId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public void displayResponsibilities() {
        System.out.println("Can file and track complaints.");
    }

    @Override
    public String toString() {
        return "Citizen{" +
                "citizenId='" + citizenId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
