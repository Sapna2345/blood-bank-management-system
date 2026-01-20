package com.example.bloodbank.controller;

import com.example.bloodbank.model.Donor;
import com.example.bloodbank.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donors")
@CrossOrigin(origins = "*") // allows frontend to call backend
public class DonorController {

    @Autowired
    private DonorRepository donorRepository;

    // Save a new donor
    @PostMapping
    public Donor createDonor(@RequestBody Donor donor) {
        return donorRepository.save(donor);
    }

    // Get all donors
    @GetMapping
    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }

    // Get donors by blood group
    @GetMapping("/group/{bloodGroup}")
    public List<Donor> getByBloodGroup(@PathVariable String bloodGroup) {
        return donorRepository.findByBloodGroup(bloodGroup);
    }
}