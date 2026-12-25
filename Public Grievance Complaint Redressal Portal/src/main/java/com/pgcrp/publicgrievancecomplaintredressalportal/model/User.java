
package com.pgcrp.publicgrievancecomplaintredressalportal.model;

import com.pgcrp.publicgrievancecomplaintredressalportal.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;

@MappedSuperclass
public abstract class User extends BaseEntity {

    @Column(name = "name", length = 100, nullable = false)
    protected String name;

    @Column(name = "email", length = 100, nullable = false)
    protected String email;

    @Transient
    protected String role;

    protected User() {
        super();
    }

    public User(String name, String email, String role) {
        super();
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public abstract void displayResponsibilities();
}
