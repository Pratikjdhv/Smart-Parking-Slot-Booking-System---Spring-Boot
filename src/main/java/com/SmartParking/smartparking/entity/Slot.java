package com.SmartParking.smartparking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "slots")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Slot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "slot_number", nullable = false)
    private String slotNumber;

    @Column(nullable = false)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SlotStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "vehicle_type", nullable = false)
    private VehicleType vehicleType;

    // Enums
    public enum SlotStatus {
        AVAILABLE, BOOKED
    }

    public enum VehicleType {
        TWO_WHEELER, FOUR_WHEELER
    }
}