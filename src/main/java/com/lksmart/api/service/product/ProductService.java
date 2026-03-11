package com.lksmart.api.service.product;

import java.util.List;

import com.lksmart.api.dto.product.ProductRequestDTO;
import com.lksmart.api.dto.product.ProductResponseDTO;

public interface ProductService {

    ProductResponseDTO create(ProductRequestDTO request);

    ProductResponseDTO update(Long id, ProductRequestDTO request);

    ProductResponseDTO getById(Long id);

    List<ProductResponseDTO> getAll();

    void delete(Long id);
}
