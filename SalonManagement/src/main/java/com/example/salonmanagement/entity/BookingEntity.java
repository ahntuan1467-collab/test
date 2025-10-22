package com.example.salonmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private String timeSlot; // ví dụ "09:00-10:00"
    private String status; // ví dụ "PENDING", "CONFIRMED", "CANCELLED"

    private Long customerId;
    private Long serviceId;
}
