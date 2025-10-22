package com.example.salonmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "product_usage")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductUsageEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;
    private Integer quantity;
    private Long serviceId;
}
