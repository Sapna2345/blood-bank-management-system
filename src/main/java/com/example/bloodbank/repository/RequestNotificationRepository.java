package com.example.bloodbank.repository;

import com.example.bloodbank.model.RequestNotification;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RequestNotificationRepository extends JpaRepository<RequestNotification, Long> {
    // you can add query methods later (findByRequestId etc.)
}
