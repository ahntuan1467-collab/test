package com.example.salonmanagement.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PromotionDTO {
    private Long id;
    @NotBlank private String code;
    private String description;
    @Min(value = 0, message = "Giảm giá >= 0")
    private Double discount;
    private LocalDate startDate;
    private LocalDate endDate;
}
