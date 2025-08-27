package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.UserPaymentStatus; // ✅ Required import

@Repository
public interface UserPaymentStatusRepository extends JpaRepository<UserPaymentStatus, Long> {
    // Add custom query methods if needed
}
