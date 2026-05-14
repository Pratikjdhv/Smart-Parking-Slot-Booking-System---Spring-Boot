package com.SmartParking.smartparking.dto;

import com.SmartParking.smartparking.entity.Slot;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SlotResponse {

    private Long id;
    private String slotNumber;
    private String location;
    private String status;
    private String vehicleType;
    private Integer ratePerHour;

    public static SlotResponse fromEntity(Slot slot) {

        // Calculate rate based on vehicle type
        int rate = slot.getVehicleType() ==
                Slot.VehicleType.TWO_WHEELER ? 20 : 40;

        return SlotResponse.builder()
                .id(slot.getId())
                .slotNumber(slot.getSlotNumber())
                .location(slot.getLocation())
                .status(slot.getStatus().name())
                .vehicleType(slot.getVehicleType().name())
                .ratePerHour(rate)
                .build();
    }
}
