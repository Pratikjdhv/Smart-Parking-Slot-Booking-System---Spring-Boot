package com.SmartParking.smartparking.repository;

import com.SmartParking.smartparking.entity.Booking;
import com.SmartParking.smartparking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingRepository
        extends JpaRepository<Booking, Long> {

    // Get all bookings of a specific user
    // Used in "My Bookings" feature
    List<Booking> findByUser(User user);

    // Get all bookings of a specific user
    // by user id directly
    List<Booking> findByUserId(Long userId);

    // Get all bookings for a specific slot
    List<Booking> findBySlotId(Long slotId);

    // Get bookings by status
    List<Booking> findByStatus(
            Booking.BookingStatus status);
}