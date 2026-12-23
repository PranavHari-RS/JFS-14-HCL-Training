
package com.pgcrp.publicgrievancecomplaintredressalportal.repository;

import com.pgcrp.publicgrievancecomplaintredressalportal.model.ComplaintFeedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplaintFeedbackRepository
        extends JpaRepository<ComplaintFeedback, Long> {

    List<ComplaintFeedback> findByComplaint_ComplaintId(String complaintId);
}
