package com.college.faculty_substitution.controller;

import com.college.faculty_substitution.model.SubstitutionRequest;
import com.college.faculty_substitution.repository.SubstitutionRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/substitution")
@CrossOrigin(origins = "*")
public class SubstitutionRequestController {

    @Autowired
    private SubstitutionRequestRepository requestRepo;

    // ✅ Send a new substitution request
    @PostMapping("/request")
    public ResponseEntity<String> sendRequest(@RequestBody SubstitutionRequest request) {
        request.setStatus("PENDING"); // Default status
        requestRepo.save(request);
        return ResponseEntity.ok("Request sent successfully");
    }

    // ✅ View requests sent *by* a faculty
    @GetMapping("/sent/{facultyId}")
    public ResponseEntity<List<SubstitutionRequest>> getSentRequests(@PathVariable String facultyId) {
        return ResponseEntity.ok(requestRepo.findByFromFacultyId(facultyId));
    }

    // ✅ View requests *to* a faculty (incoming)
    @GetMapping("/received/{facultyId}")
    public ResponseEntity<List<SubstitutionRequest>> getReceivedRequests(@PathVariable String facultyId) {
        return ResponseEntity.ok(requestRepo.findByToFacultyId(facultyId));
    }

    // ✅ Update request status (accept/reject)
    @PutMapping("/update/{requestId}")
    public ResponseEntity<String> updateRequestStatus(@PathVariable Long requestId, @RequestParam String status) {
        return requestRepo.findById(requestId).map(req -> {
            req.setStatus(status.toUpperCase());
            requestRepo.save(req);
            return ResponseEntity.ok("Request " + status.toUpperCase());
        }).orElse(ResponseEntity.notFound().build());
    }
}
