package com.lksmart.api.service.product;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.lksmart.api.dto.product.ProductRequestDTO;
import com.lksmart.api.dto.product.ProductResponseDTO;
import com.lksmart.api.entity.Category;
import com.lksmart.api.entity.Product;
import com.lksmart.api.exception.ResourceNotFoundException;
import com.lksmart.api.mapper.ProductMapper;
import com.lksmart.api.repository.CategoryRepository;
import com.lksmart.api.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponseDTO create(ProductRequestDTO request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setCategory(category);
        product.setCreatedAt(LocalDateTime.now());

        productRepository.save(product);

        return productMapper.toDTO(product);
    }

    @Override
    public ProductResponseDTO update(Long id, ProductRequestDTO request) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setCategory(category);

        productRepository.save(product);

        return productMapper.toDTO(product);
    }

    @Override
    public ProductResponseDTO getById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return productMapper.toDTO(product);
    }

    @Override
    public List<ProductResponseDTO> getAll() {

        return productRepository.findAll()
                .stream()
                .map(productMapper::toDTO)
                .toList();
    }

    @Override
    public void delete(Long id) {

        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("product not found");
        }

        productRepository.deleteById(id);
    }
}