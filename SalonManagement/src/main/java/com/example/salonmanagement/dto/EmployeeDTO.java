package com.example.salonmanagement.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeDTO {
    private Long id;

    @NotBlank(message = "Tên nhân viên không được để trống")
    private String name;

    private String position;

    @Pattern(regexp = "^(0[0-9]{9})$", message = "Số điện thoại không hợp lệ")
    private String phone;

    @Min(value = 0, message = "Lương phải >= 0")
    private Double salary;
}
