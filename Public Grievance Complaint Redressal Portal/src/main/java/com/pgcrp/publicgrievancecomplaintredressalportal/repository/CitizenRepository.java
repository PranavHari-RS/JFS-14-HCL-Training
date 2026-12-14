package com.pgcrp.publicgrievancecomplaintredressalportal.repository;

import com.pgcrp.publicgrievancecomplaintredressalportal.model.Citizen;
import org.springframework.stereotype.Repository;

@Repository
public class CitizenRepository
        extends InMemoryRepository<Citizen, String> {

    public CitizenRepository() {
        super(Citizen::getCitizenId);
    }
}