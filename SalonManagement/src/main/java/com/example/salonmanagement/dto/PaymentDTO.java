package com.example.salonmanagement.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentDTO {
    private Long id;

    @NotNull(message = "Số tiền không được để trống")
    @Min(value = 0, message = "Số tiền phải >= 0")
    private Double amount;

    private LocalDate date;
    private String method;

    @NotNull(message = "bookingId không được để trống")
    private Long bookingId;
}
