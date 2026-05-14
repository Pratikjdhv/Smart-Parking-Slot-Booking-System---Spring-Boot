package com.SmartParking.smartparking.controller;

import com.SmartParking.smartparking.dto.ApiResponse;
import com.SmartParking.smartparking.dto.SlotResponse;
import com.SmartParking.smartparking.service.SlotService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/slots")
@RequiredArgsConstructor
@Slf4j
public class SlotController {

    private final SlotService slotService;

    // ─── GET ALL SLOTS ─────────────────────────────────────
    // GET /api/slots
    @GetMapping
    public ResponseEntity<ApiResponse<List<SlotResponse>>>
    getAllSlots() {

        log.info("Get all slots request");

        List<SlotResponse> slots =
                slotService.getAllSlots();

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Slots fetched successfully!",
                        slots));
    }

    // ─── FILTER SLOTS ──────────────────────────────────────
    // GET /api/slots/filter?location=mall&vehicleType=TWO_WHEELER
    @GetMapping("/filter")
    public ResponseEntity<ApiResponse<List<SlotResponse>>>
    getFilteredSlots(
            @RequestParam(required = false)
            String location,
            @RequestParam(required = false)
            String vehicleType) {

        log.info("Filter slots - location: {}, type: {}",
                location, vehicleType);

        try {
            List<SlotResponse> slots =
                    slotService.getFilteredSlots(
                            location, vehicleType);

            return ResponseEntity.ok(
                    ApiResponse.success(
                            "Filtered slots fetched!",
                            slots));

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(
                            e.getMessage()));
        }
    }

    // ─── GET SLOT BY ID ────────────────────────────────────
    // GET /api/slots/5
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SlotResponse>>
    getSlotById(@PathVariable Long id) {

        log.info("Get slot by id: {}", id);

        try {
            SlotResponse slot =
                    slotService.getSlotById(id);

            return ResponseEntity.ok(
                    ApiResponse.success(
                            "Slot found!",
                            slot));

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(
                            e.getMessage()));
        }
    }
}