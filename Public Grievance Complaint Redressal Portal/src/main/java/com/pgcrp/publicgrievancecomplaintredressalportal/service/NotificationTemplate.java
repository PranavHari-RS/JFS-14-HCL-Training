
package com.pgcrp.publicgrievancecomplaintredressalportal.service;

import com.pgcrp.publicgrievancecomplaintredressalportal.model.Complaint;
import org.springframework.stereotype.Component;

@Component
public class NotificationTemplate {

    public String complaintStatusNotification(Complaint complaint) {

        return """
                ========================================
                   PUBLIC GRIEVANCE PORTAL
                ========================================

                Dear Citizen,

                Your complaint status has been updated.

                Complaint ID : %s
                Category     : %s
                Location     : %s
                New Status   : %s

                Thank you for using the Public Grievance
                Complaint Redressal Portal.

                ========================================
                """.formatted(
                complaint.getComplaintId(),
                complaint.getCategory(),
                complaint.getLocation(),
                complaint.getStatus()
        );
    }
}
