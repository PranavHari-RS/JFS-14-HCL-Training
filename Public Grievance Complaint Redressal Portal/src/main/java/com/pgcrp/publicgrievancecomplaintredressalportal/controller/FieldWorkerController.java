package com.pgcrp.publicgrievancecomplaintredressalportal.controller;

import com.pgcrp.publicgrievancecomplaintredressalportal.dto.FieldWorkerRequest;
import com.pgcrp.publicgrievancecomplaintredressalportal.dto.FieldWorkerResponse;
import com.pgcrp.publicgrievancecomplaintredressalportal.service.FieldWorkerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/field-workers")
public class FieldWorkerController {

    private final FieldWorkerService fieldWorkerService;

    public FieldWorkerController(FieldWorkerService fieldWorkerService) {
        this.fieldWorkerService = fieldWorkerService;
    }

    @PostMapping
    public ResponseEntity<FieldWorkerResponse> register(
            @Valid @RequestBody FieldWorkerRequest request) {
        FieldWorkerResponse response = fieldWorkerService.register(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{workerId}")
                .buildAndExpand(response.workerId())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping
    public ResponseEntity<List<FieldWorkerResponse>> findAll() {
        return ResponseEntity.ok(fieldWorkerService.findAll());
    }

    @GetMapping("/{workerId}")
    public ResponseEntity<FieldWorkerResponse> findById(
            @PathVariable String workerId) {
        return ResponseEntity.ok(fieldWorkerService.findById(workerId));
    }

    @PutMapping("/{workerId}")
    public ResponseEntity<FieldWorkerResponse> update(
            @PathVariable String workerId,
            @Valid @RequestBody FieldWorkerRequest request) {
        return ResponseEntity.ok(fieldWorkerService.update(workerId, request));
    }

    @DeleteMapping("/{workerId}")
    public ResponseEntity<Void> delete(@PathVariable String workerId) {
        fieldWorkerService.delete(workerId);
        return ResponseEntity.noContent().build();
    }
}
