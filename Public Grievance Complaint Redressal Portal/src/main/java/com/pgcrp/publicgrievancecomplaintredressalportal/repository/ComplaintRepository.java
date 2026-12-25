
package com.pgcrp.publicgrievancecomplaintredressalportal.repository;

import com.pgcrp.publicgrievancecomplaintredressalportal.model.Complaint;
import com.pgcrp.publicgrievancecomplaintredressalportal.model.ComplaintStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ComplaintRepository
        extends JpaRepository<Complaint, String> {

    Optional<Complaint> findFirstByStatusOrderByCreatedAtAsc(
            ComplaintStatus status
    );

    boolean existsByAssignedWorker_WorkerId(String workerId);
}
