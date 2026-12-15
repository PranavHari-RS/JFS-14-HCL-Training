
package com.pgcrp.publicgrievancecomplaintredressalportal.controller;

import com.pgcrp.publicgrievancecomplaintredressalportal.dto.ComplaintRequest;
import com.pgcrp.publicgrievancecomplaintredressalportal.dto.ComplaintResponseDto;
import com.pgcrp.publicgrievancecomplaintredressalportal.service.ComplaintService;
import com.pgcrp.publicgrievancecomplaintredressalportal.model.Complaint;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.pgcrp.publicgrievancecomplaintredressalportal.dto.ComplaintUpdateRequest;
import com.pgcrp.publicgrievancecomplaintredressalportal.dto.ComplaintStatusUpdateRequest;
import com.pgcrp.publicgrievancecomplaintredressalportal.dto.ComplaintPatchRequest;
import com.pgcrp.publicgrievancecomplaintredressalportal.dto.ComplaintFeedbackRequest;
import com.pgcrp.publicgrievancecomplaintredressalportal.model.ComplaintFeedback;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @PostMapping
    public ResponseEntity<ComplaintResponseDto> fileComplaint(
            @RequestBody @Valid ComplaintRequest request) {

        Complaint complaint = complaintService.fileComplaint(
                request.citizenId(),
                request.category(),
                request.description(),
                request.location(),
                request.priority()
        );

        ComplaintResponseDto response = new ComplaintResponseDto(
                complaint.getComplaintId(),
                complaint.getCitizenId(),
                complaint.getCategory(),
                complaint.getDescription(),
                complaint.getLocation(),
                complaint.getStatus(),
                complaint.getPriority(),
                complaint.getAssignedWorkerId(),
                complaint.isEscalated(),
                complaint.getRating()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{complaintId}")
    public ResponseEntity<ComplaintResponseDto> getComplaintById(
            @PathVariable String complaintId) {

        Complaint complaint =
                complaintService.getComplaintById(complaintId);

        ComplaintResponseDto response = new ComplaintResponseDto(
                complaint.getComplaintId(),
                complaint.getCitizenId(),
                complaint.getCategory(),
                complaint.getDescription(),
                complaint.getLocation(),
                complaint.getStatus(),
                complaint.getPriority(),
                complaint.getAssignedWorkerId(),
                complaint.isEscalated(),
                complaint.getRating()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<java.util.List<ComplaintResponseDto>> getAllComplaints() {

        java.util.List<ComplaintResponseDto> responses =
                complaintService.getAllComplaints()
                        .stream()
                        .map(complaint -> new ComplaintResponseDto(
                                complaint.getComplaintId(),
                                complaint.getCitizenId(),
                                complaint.getCategory(),
                                complaint.getDescription(),
                                complaint.getLocation(),
                                complaint.getStatus(),
                                complaint.getPriority(),
                                complaint.getAssignedWorkerId(),
                                complaint.isEscalated(),
                                complaint.getRating()
                        ))
                        .toList();

        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{complaintId}")
    public ResponseEntity<ComplaintResponseDto> updateComplaint(
            @PathVariable String complaintId,
            @RequestBody @Valid ComplaintUpdateRequest request) {

        Complaint complaint = complaintService.updateComplaint(
                complaintId,
                request.description(),
                request.location(),
                request.priority()
        );

        ComplaintResponseDto response = new ComplaintResponseDto(
                complaint.getComplaintId(),
                complaint.getCitizenId(),
                complaint.getCategory(),
                complaint.getDescription(),
                complaint.getLocation(),
                complaint.getStatus(),
                complaint.getPriority(),
                complaint.getAssignedWorkerId(),
                complaint.isEscalated(),
                complaint.getRating()
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{complaintId}")
    public ResponseEntity<ComplaintResponseDto> patchComplaint(
            @PathVariable String complaintId,
            @RequestBody @Valid ComplaintPatchRequest request) {

        Complaint complaint = complaintService.patchComplaint(
                complaintId,
                request.description(),
                request.location(),
                request.priority()
        );

        ComplaintResponseDto response = new ComplaintResponseDto(
                complaint.getComplaintId(), complaint.getCitizenId(),
                complaint.getCategory(), complaint.getDescription(),
                complaint.getLocation(), complaint.getStatus(),
                complaint.getPriority(), complaint.getAssignedWorkerId(),
                complaint.isEscalated(), complaint.getRating()
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{complaintId}/status")
    public ResponseEntity<ComplaintResponseDto> updateComplaintStatus(
            @PathVariable String complaintId,
            @RequestBody @Valid ComplaintStatusUpdateRequest request) {

        complaintService.updateComplaintStatus(
                complaintId,
                request.status()
        );

        Complaint complaint =
                complaintService.getComplaintById(complaintId);

        ComplaintResponseDto response = new ComplaintResponseDto(
                complaint.getComplaintId(),
                complaint.getCitizenId(),
                complaint.getCategory(),
                complaint.getDescription(),
                complaint.getLocation(),
                complaint.getStatus(),
                complaint.getPriority(),
                complaint.getAssignedWorkerId(),
                complaint.isEscalated(),
                complaint.getRating()
        );

        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{complaintId}")
    public ResponseEntity<Void> deleteComplaint(
            @PathVariable String complaintId) {

        complaintService.deleteComplaint(complaintId);

        return ResponseEntity.noContent().build();
    }
    @PostMapping("/{complaintId}/feedback")
    public ResponseEntity<String> submitFeedback(
            @PathVariable String complaintId,
            @RequestBody @Valid ComplaintFeedbackRequest request) {

        complaintService.rateComplaint(
                complaintId,
                request.rating(),
                request.comments()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Feedback submitted successfully.");
    }

    @GetMapping("/{complaintId}/feedback")
    public ResponseEntity<java.util.List<ComplaintFeedback>> getComplaintFeedback(
            @PathVariable String complaintId) {

        java.util.List<ComplaintFeedback> feedback =
                complaintService.getComplaintFeedback(complaintId);

        return ResponseEntity.ok(feedback);
    }
}
