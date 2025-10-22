package com.example.salonmanagement.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerDTO {
    private Long id;

    @NotBlank(message = "Tên khách hàng không được để trống")
    private String name;

    @Pattern(regexp = "^(0[0-9]{9})$", message = "Số điện thoại không hợp lệ")
    private String phone;

    @Email(message = "Email không hợp lệ")
    private String email;

    private String memberType;

    @Min(value = 0, message = "Điểm tích lũy phải >= 0")
    private Integer loyaltyPoints;
}
