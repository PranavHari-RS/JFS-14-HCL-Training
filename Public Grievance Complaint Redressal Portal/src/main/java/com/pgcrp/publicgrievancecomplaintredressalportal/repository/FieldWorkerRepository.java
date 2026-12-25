package com.pgcrp.publicgrievancecomplaintredressalportal.repository;

import com.pgcrp.publicgrievancecomplaintredressalportal.model.FieldWorker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FieldWorkerRepository
        extends JpaRepository<FieldWorker, String> {

    boolean existsByEmail(String email);

    boolean existsByEmailAndWorkerIdNot(String email, String workerId);
}