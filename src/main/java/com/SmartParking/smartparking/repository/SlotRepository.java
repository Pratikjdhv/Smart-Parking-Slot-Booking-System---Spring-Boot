package com.SmartParking.smartparking.repository;

import com.SmartParking.smartparking.entity.Slot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SlotRepository
        extends JpaRepository<Slot, Long> {

    // Get slots by location
    List<Slot> findByLocation(String location);

    // Get slots by vehicle type
    List<Slot> findByVehicleType(
            Slot.VehicleType vehicleType);

    // Get slots by status
    List<Slot> findByStatus(
            Slot.SlotStatus status);

    // Get slots by location AND vehicle type
    List<Slot> findByLocationAndVehicleType(
            String location,
            Slot.VehicleType vehicleType);

    // Get slots by location AND status
    List<Slot> findByLocationAndStatus(
            String location,
            Slot.SlotStatus status);

    // Get slots by vehicleType AND status
    List<Slot> findByVehicleTypeAndStatus(
            Slot.VehicleType vehicleType,
            Slot.SlotStatus status);

    // Get slots by all 3 filters
    List<Slot> findByLocationAndVehicleTypeAndStatus(
            String location,
            Slot.VehicleType vehicleType,
            Slot.SlotStatus status);
}