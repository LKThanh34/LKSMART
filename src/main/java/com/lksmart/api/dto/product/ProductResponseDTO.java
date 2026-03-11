package com.lksmart.api.dto.product;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ProductResponseDTO {
    private Long id;
    private String name;
    private String description;
    private String categoryName;
    private LocalDateTime createdAt;
}
