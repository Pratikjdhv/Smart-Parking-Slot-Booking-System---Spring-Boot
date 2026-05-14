package com.SmartParking.smartparking.controller;

import com.SmartParking.smartparking.dto.ApiResponse;
import com.SmartParking.smartparking.dto.SlotResponse;
import com.SmartParking.smartparking.service.SlotService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Slf4j
public class AdminController {

    private final SlotService slotService;

    // ─── ADD NEW SLOT ──────────────────────────────────────
    // POST /api/admin/slots
    @PostMapping("/slots")
    public ResponseEntity<ApiResponse<SlotResponse>>
    addSlot(
            @RequestParam String slotNumber,
            @RequestParam String location,
            @RequestParam String vehicleType) {

        log.info("Admin adding slot: {} at {}",
                slotNumber, location);

        try {
            SlotResponse slot = slotService.addSlot(
                    slotNumber, location, vehicleType);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(ApiResponse.success(
                            "Slot added successfully!",
                            slot));

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(
                            e.getMessage()));
        }
    }
}