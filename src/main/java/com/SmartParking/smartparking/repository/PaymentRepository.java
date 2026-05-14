package com.SmartParking.smartparking.repository;

import com.SmartParking.smartparking.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository
        extends JpaRepository<Payment, Long> {

    // Get payment by booking id
    Optional<Payment> findByBookingId(Long bookingId);

    // Get all payments by user id
    List<Payment> findByUserId(Long userId);
}