package com.example.bloodbank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.bloodbank.repository.BloodRequestRepository;
import com.example.bloodbank.repository.DonorRepository;
import com.example.bloodbank.repository.RequestNotificationRepository;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private BloodRequestRepository requestRepo;            // FIXED: correct repository

    @Autowired
    private DonorRepository donorRepo;

    @Autowired
    private RequestNotificationRepository notifRepo;

    // delete notifications first (to avoid FK constraint when requests reference notifications)
    @DeleteMapping("/notifications/all")
    public ResponseEntity<String> deleteAllNotifications() {
        try {
            notifRepo.deleteAll();
            return ResponseEntity.ok("All notifications deleted!");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to delete notifications: " + e.getMessage());
        }
    }

    // delete requests next
    @DeleteMapping("/requests/all")
    public ResponseEntity<String> deleteAllRequests() {
        try {
            requestRepo.deleteAll();
            return ResponseEntity.ok("All requests deleted!");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to delete requests: " + e.getMessage());
        }
    }

    // delete donors (do this after requests/notifications if donors referenced requests)
    @DeleteMapping("/donors/all")
    public ResponseEntity<String> deleteAllDonors() {
        try {
            donorRepo.deleteAll();
            return ResponseEntity.ok("All donors deleted!");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to delete donors: " + e.getMessage());
        }
    }
}