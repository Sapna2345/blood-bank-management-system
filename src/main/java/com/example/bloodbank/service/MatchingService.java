package com.example.bloodbank.service;

import com.example.bloodbank.model.BloodRequest;
import com.example.bloodbank.model.Donor;
import com.example.bloodbank.repository.BloodRequestRepository;
import com.example.bloodbank.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchingService {

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private BloodRequestRepository bloodRequestRepository;

    // Basic matching: find donors with same blood group
    public List<Donor> findMatchingDonors(BloodRequest request) {
        return donorRepository.findByBloodGroup(request.getBloodGroup());
    }

    // Save request and return matching donors (will later send notifications)
    public List<Donor> processRequest(BloodRequest request) {
        bloodRequestRepository.save(request);
        return findMatchingDonors(request);
    }
}