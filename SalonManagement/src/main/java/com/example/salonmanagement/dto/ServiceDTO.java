package com.example.salonmanagement.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceDTO {
    private Long id;
    private String name;
    private String category;
    private Double price;
    private Integer duration; // 👈 giữ nguyên Integer để khớp với Entity
    private String description;
}
