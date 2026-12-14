package com.pgcrp.publicgrievancecomplaintredressalportal.repository;

import com.pgcrp.publicgrievancecomplaintredressalportal.model.FieldWorker;
import org.springframework.stereotype.Repository;

@Repository
public class FieldWorkerRepository
        extends InMemoryRepository<FieldWorker, String> {

    public FieldWorkerRepository() {
        super(FieldWorker::getWorkerId);
    }
}