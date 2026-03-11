package com.lksmart.api.dto.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductRequestDTO {
    
    @NotBlank
    private String name;

    private String description;

    private Double price;

    @NotNull
    private Long categoryId;

}
