package com.example.bloodbank.controller;

import com.example.bloodbank.model.BloodRequest;
import com.example.bloodbank.model.Donor;
import com.example.bloodbank.repository.BloodRequestRepository;
import com.example.bloodbank.service.MatchingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*")
public class BloodRequestController {

    @Autowired
    private BloodRequestRepository bloodRequestRepository;

    @Autowired
    private MatchingService matchingService;

    // Create a new blood request and return matching donors
    @PostMapping
    public List<Donor> createRequest(@RequestBody BloodRequest request) {
        return matchingService.processRequest(request);
    }

    // Get all requests
    @GetMapping
    public List<BloodRequest> getAllRequests() {
        return bloodRequestRepository.findAll();
    }
    @GetMapping("/{id}/matches")
    public List<Donor> getMatches(@PathVariable Long id) {
        BloodRequest request = bloodRequestRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Request not found: " + id));
        return matchingService.findMatchingDonors(request);
    }
}