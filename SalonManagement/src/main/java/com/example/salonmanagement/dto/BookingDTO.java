package com.example.salonmanagement.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingDTO {
    private Long id;

    @NotNull(message = "Ngày đặt không được để trống")
    private LocalDate date;

    private String timeSlot;
    private String status;

    @NotNull(message = "customerId không được để trống")
    private Long customerId;

    @NotNull(message = "serviceId không được để trống")
    private Long serviceId;
}
