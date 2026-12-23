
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
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/v1/complaints")
@Tag(
        name = "Complaint Management",
        description = "APIs for filing, tracking, updating, deleting and managing public grievances"
)
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @Operation(
            summary = "File a new complaint",
            description = "Allows citizens to register a new public grievance."
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Details required to register a complaint",
            required = true,
            content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(
                            name = "Valid Complaint Request",
                            value = """
                {
                  "citizenId": "CIT001",
                  "category": "WATER",
                  "description": "Water leakage on the main road",
                  "location": "Karur Main Road",
                  "priority": "HIGH"
                }
                """
                    )
            )
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Complaint successfully created",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ComplaintResponseDto.class),
                            examples = @ExampleObject(
                                    name = "Complaint Created",
                                    value = """
                    {
                      "complaintId": "C9001",
                      "citizenId": "CIT001",
                      "category": "WATER",
                      "description": "Water leakage on the main road",
                      "location": "Karur Main Road",
                      "status": "REGISTERED",
                      "priority": "HIGH",
                      "assignedWorkerId": null,
                      "escalated": false,
                      "rating": 0
                    }
                    """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid complaint details or validation failure",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Validation Error",
                                    value = """
                    {
                      "success": false,
                      "message": "Request validation failed",
                      "errors": {
                        "citizenId": "Citizen ID is required",
                        "description": "Description must be between 10 and 1000 characters"
                      }
                    }
                    """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })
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


    @Operation(
            summary = "Get complaint by ID",
            description = "Retrieves the details of a complaint using its complaint ID."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Complaint retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ComplaintResponseDto.class),
                            examples = @ExampleObject(
                                    name = "Complaint Found",
                                    value = """
                                        {
                                          "complaintId": "C9001",
                                          "citizenId": "CIT001",
                                          "category": "WATER",
                                          "description": "Water leakage on the main road",
                                          "location": "Karur Main Road",
                                          "status": "REGISTERED",
                                          "priority": "HIGH",
                                          "assignedWorkerId": null,
                                          "escalated": false,
                                          "rating": 0
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Complaint not found",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "success": false,
                                          "message": "Complaint not found"
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })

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


    @Operation(
            summary = "Get all complaints",
            description = "Retrieves a list of all complaints registered in the portal."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Complaints retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Complaint List",
                                    value = """
                                        [
                                          {
                                            "complaintId": "C9001",
                                            "citizenId": "CIT001",
                                            "category": "WATER",
                                            "description": "Water leakage on the main road",
                                            "location": "Karur Main Road",
                                            "status": "REGISTERED",
                                            "priority": "HIGH",
                                            "assignedWorkerId": null,
                                            "escalated": false,
                                            "rating": 0
                                          }
                                        ]
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })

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

    @Operation(
            summary = "Get complaints with pagination and sorting",
            description = "Retrieves complaints page by page with configurable sorting."
    )
    @GetMapping("/page")
    public ResponseEntity<Page<ComplaintResponseDto>> getComplaintsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String direction) {

        Page<ComplaintResponseDto> responses =
                complaintService.getComplaintsPaginated(
                        page, size, sortBy, direction
                ).map(complaint -> new ComplaintResponseDto(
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
                ));

        return ResponseEntity.ok(responses);
    }

    @Operation(
            summary = "Update complaint",
            description = "Updates the description, location and priority of an existing complaint."
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            description = "Updated complaint details",
            content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(
                            name = "Update Complaint Request",
                            value = """
                                {
                                  "description": "Water leakage near the public park",
                                  "location": "Karur Bus Stand Road",
                                  "priority": "HIGH"
                                }
                                """
                    )
            )
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Complaint updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ComplaintResponseDto.class),
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "complaintId": "C9001",
                                          "citizenId": "CIT001",
                                          "category": "WATER",
                                          "description": "Water leakage near the public park",
                                          "location": "Karur Bus Stand Road",
                                          "status": "REGISTERED",
                                          "priority": "HIGH",
                                          "assignedWorkerId": null,
                                          "escalated": false,
                                          "rating": 0
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request or validation failure",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "success": false,
                                          "message": "Request validation failed",
                                          "errors": {
                                            "description": "Description is required"
                                          }
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Complaint not found",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "success": false,
                                          "message": "Complaint not found"
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })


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



    @Operation(
            summary = "Partially update complaint",
            description = "Updates one or more complaint fields. Description, location and priority are optional."
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            description = "Provide only the fields that need to be updated.",
            content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(
                            name = "Partial Update Request",
                            value = """
                                {
                                  "description": "Water leakage near the public park"
                                }
                                """
                    )
            )
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Complaint partially updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ComplaintResponseDto.class),
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "complaintId": "C9001",
                                          "citizenId": "CIT001",
                                          "category": "WATER",
                                          "description": "Water leakage near the public park",
                                          "location": "Karur Main Road",
                                          "status": "REGISTERED",
                                          "priority": "HIGH",
                                          "assignedWorkerId": null,
                                          "escalated": false,
                                          "rating": 0
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request or validation failure",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "success": false,
                                          "message": "Request validation failed",
                                          "errors": {
                                            "description": "Description must be between 10 and 1000 characters"
                                          }
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Complaint not found",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "success": false,
                                          "message": "Complaint not found"
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })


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



    @Operation(
            summary = "Update complaint status",
            description = "Updates the status of an existing complaint."
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            description = "Provide the new complaint status. Remarks are accepted but are not currently processed by the controller.",
            content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(
                            name = "Status Update Request",
                            value = """
                                {
                                  "status": "IN_PROGRESS",
                                  "remarks": "Work has started on the complaint"
                                }
                                """
                    )
            )
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Complaint status updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ComplaintResponseDto.class),
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "complaintId": "C9001",
                                          "citizenId": "CIT001",
                                          "category": "WATER",
                                          "description": "Water leakage on the main road",
                                          "location": "Karur Main Road",
                                          "status": "IN_PROGRESS",
                                          "priority": "HIGH",
                                          "assignedWorkerId": null,
                                          "escalated": false,
                                          "rating": 0
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid status or validation failure",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "success": false,
                                          "message": "Request validation failed",
                                          "errors": {
                                            "status": "Invalid complaint status"
                                          }
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Complaint not found",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "success": false,
                                          "message": "Complaint not found"
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })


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



    @Operation(
            summary = "Delete complaint",
            description = "Deletes an existing complaint using its complaint ID."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Complaint deleted successfully. No response body is returned."
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Complaint not found",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "success": false,
                                          "message": "Complaint not found"
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })

    @DeleteMapping("/{complaintId}")
    public ResponseEntity<Void> deleteComplaint(
            @PathVariable String complaintId) {

        complaintService.deleteComplaint(complaintId);

        return ResponseEntity.noContent().build();
    }



    @Operation(
            summary = "Submit complaint feedback",
            description = "Allows a citizen to submit a rating and optional comments for a complaint."
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            description = "Feedback details with a rating between 1 and 5.",
            content = @Content(
                    mediaType = "application/json",
                    examples = @ExampleObject(
                            name = "Feedback Request",
                            value = """
                                {
                                  "rating": 5,
                                  "comments": "The complaint was resolved quickly. Excellent service."
                                }
                                """
                    )
            )
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Feedback submitted successfully",
                    content = @Content(
                            mediaType = "text/plain",
                            examples = @ExampleObject(
                                    value = "Feedback submitted successfully."
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid feedback or validation failure",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "success": false,
                                          "message": "Request validation failed",
                                          "errors": {
                                            "rating": "Rating cannot exceed 5"
                                          }
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Complaint not found",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "success": false,
                                          "message": "Complaint not found"
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })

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



    @Operation(
            summary = "Get complaint feedback",
            description = "Retrieves all feedback entries submitted for a specific complaint."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Feedback retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Feedback List",
                                    value = """
                                        [
                                          {
                                            "rating": 5,
                                            "comments": "The complaint was resolved quickly. Excellent service."
                                          }
                                        ]
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Complaint not found",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                        {
                                          "success": false,
                                          "message": "Complaint not found"
                                        }
                                        """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })

    @GetMapping("/{complaintId}/feedback")
    public ResponseEntity<java.util.List<ComplaintFeedback>> getComplaintFeedback(
            @PathVariable String complaintId) {

        java.util.List<ComplaintFeedback> feedback =
                complaintService.getComplaintFeedback(complaintId);

        return ResponseEntity.ok(feedback);
    }
}
