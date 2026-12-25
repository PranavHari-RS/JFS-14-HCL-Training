
package com.pgcrp.publicgrievancecomplaintredressalportal.service;

import com.pgcrp.publicgrievancecomplaintredressalportal.dto.FieldWorkerRequest;
import com.pgcrp.publicgrievancecomplaintredressalportal.dto.FieldWorkerResponse;
import com.pgcrp.publicgrievancecomplaintredressalportal.model.FieldWorker;
import com.pgcrp.publicgrievancecomplaintredressalportal.repository.ComplaintRepository;
import com.pgcrp.publicgrievancecomplaintredressalportal.repository.FieldWorkerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class FieldWorkerService {

    private final FieldWorkerRepository fieldWorkerRepository;
    private final ComplaintRepository complaintRepository;

    public FieldWorkerService(
            FieldWorkerRepository fieldWorkerRepository,
            ComplaintRepository complaintRepository) {
        this.fieldWorkerRepository = fieldWorkerRepository;
        this.complaintRepository = complaintRepository;
    }

    public FieldWorkerResponse register(FieldWorkerRequest request) {

        if (fieldWorkerRepository.existsById(request.workerId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A field worker with this worker ID already exists"
            );
        }

        if (fieldWorkerRepository.existsByEmail(request.email())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A field worker with this email already exists"
            );
        }

        FieldWorker worker = new FieldWorker(
                request.workerId(),
                request.name(),
                request.email(),
                request.department(),
                request.phoneNumber(),
                request.available()
        );

        return toResponse(fieldWorkerRepository.save(worker));
    }

    @Transactional(readOnly = true)
    public List<FieldWorkerResponse> findAll() {
        return fieldWorkerRepository.findAll()
                .stream()
                .map(FieldWorkerService::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public FieldWorkerResponse findById(String workerId) {
        return fieldWorkerRepository.findById(workerId)
                .map(FieldWorkerService::toResponse)
                .orElseThrow(() -> notFound(workerId));
    }

    public FieldWorkerResponse update(
            String workerId,
            FieldWorkerRequest request) {

        if (!workerId.equals(request.workerId())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Worker ID in the request must match the path"
            );
        }

        FieldWorker existingWorker = fieldWorkerRepository.findById(workerId)
                .orElseThrow(() -> notFound(workerId));

        boolean emailUsedByAnotherWorker =
                fieldWorkerRepository.existsByEmailAndWorkerIdNot(
                        request.email(), workerId
                );

        if (emailUsedByAnotherWorker) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A field worker with this email already exists"
            );
        }

        existingWorker.setName(request.name());
        existingWorker.setEmail(request.email());
        existingWorker.setDepartment(request.department());
        existingWorker.setPhoneNumber(request.phoneNumber());
        existingWorker.setAvailable(request.available());

        return toResponse(fieldWorkerRepository.save(existingWorker));
    }

    public void delete(String workerId) {

        FieldWorker worker = fieldWorkerRepository.findById(workerId)
                .orElseThrow(() -> notFound(workerId));

        boolean hasAssignedComplaints =
                complaintRepository.existsByAssignedWorker_WorkerId(workerId);

        if (hasAssignedComplaints) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Field worker cannot be deleted while complaints are assigned"
            );
        }

        fieldWorkerRepository.delete(worker);
    }

    private static FieldWorkerResponse toResponse(FieldWorker worker) {
        return new FieldWorkerResponse(
                worker.getWorkerId(),
                worker.getName(),
                worker.getEmail(),
                worker.getDepartment(),
                worker.getPhoneNumber(),
                worker.isAvailable(),
                worker.getActiveComplaintCount()
        );
    }

    private static ResponseStatusException notFound(String workerId) {
        return new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Field worker not found: " + workerId
        );
    }
}
