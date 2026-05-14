package com.SmartParking.smartparking.service;

import com.SmartParking.smartparking.dto.SlotResponse;
import com.SmartParking.smartparking.entity.Slot;
import com.SmartParking.smartparking.repository.SlotRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SlotService {

    private final SlotRepository slotRepository;

    // ─── GET ALL SLOTS ─────────────────────────────────────
    public List<SlotResponse> getAllSlots() {
        log.info("Fetching all slots");

        return slotRepository.findAll()
                .stream()
                .map(SlotResponse::fromEntity)
                .collect(Collectors.toList());
    }

    // ─── FILTER SLOTS ──────────────────────────────────────
    public List<SlotResponse> getFilteredSlots(
            String location,
            String vehicleType) {

        log.info("Filtering slots - location: {}, " +
                "vehicleType: {}", location, vehicleType);

        List<Slot> slots;

        // Both filters provided
        if (location != null && vehicleType != null) {
            Slot.VehicleType vType =
                    Slot.VehicleType.valueOf(
                            vehicleType.toUpperCase());
            slots = slotRepository
                    .findByLocationAndVehicleType(
                            location, vType);
        }
        // Only location filter
        else if (location != null) {
            slots = slotRepository.findByLocation(location);
        }
        // Only vehicle type filter
        else if (vehicleType != null) {
            Slot.VehicleType vType =
                    Slot.VehicleType.valueOf(
                            vehicleType.toUpperCase());
            slots = slotRepository.findByVehicleType(vType);
        }
        // No filter — return all
        else {
            slots = slotRepository.findAll();
        }

        // Convert List<Slot> to List<SlotResponse>
        return slots.stream()
                .map(SlotResponse::fromEntity)
                .collect(Collectors.toList());
    }

    // ─── ADD NEW SLOT (Admin) ───────────────────────────────
    public SlotResponse addSlot(String slotNumber,
                                String location,
                                String vehicleType) {
        log.info("Adding new slot: {} at {}",
                slotNumber, location);

        Slot slot = Slot.builder()
                .slotNumber(slotNumber)
                .location(location)
                .status(Slot.SlotStatus.AVAILABLE)
                .vehicleType(Slot.VehicleType.valueOf(
                        vehicleType.toUpperCase()))
                .build();

        Slot savedSlot = slotRepository.save(slot);
        log.info("Slot added with id: {}", savedSlot.getId());

        return SlotResponse.fromEntity(savedSlot);
    }

    // ─── GET SLOT BY ID ────────────────────────────────────
    public SlotResponse getSlotById(Long id) {
        Slot slot = slotRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Slot not found with id: " + id));
        return SlotResponse.fromEntity(slot);
    }
}
