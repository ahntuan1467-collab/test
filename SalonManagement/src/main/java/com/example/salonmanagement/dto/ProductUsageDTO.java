package com.example.salonmanagement.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductUsageDTO {
    private Long id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String productName;

    @Min(value = 0, message = "Số lượng >= 0")
    private Integer quantity;

    @NotNull(message = "serviceId không được để trống")
    private Long serviceId;
}
