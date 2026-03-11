package com.lksmart.api.service.category;


import java.util.List;

import org.springframework.stereotype.Service;

import com.lksmart.api.dto.category.CategoryRequestDTO;
import com.lksmart.api.dto.category.CategoryResponseDTO;
import com.lksmart.api.entity.Category;
import com.lksmart.api.exception.ResourceNotFoundException;
import com.lksmart.api.mapper.CategoryMapper;
import com.lksmart.api.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public List<CategoryResponseDTO> getAll() {

        List<Category> categories = categoryRepository.findAll();

        return categoryMapper.toResponseList(categories);
    }

    @Override
    public CategoryResponseDTO getById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        return categoryMapper.toResponse(category);
    }

    @Override
    public CategoryResponseDTO create(CategoryRequestDTO request) {

        Category category = categoryMapper.toEntity(request);

        categoryRepository.save(category);

        return categoryMapper.toResponse(category);
    }

    @Override
    public CategoryResponseDTO update(Long id, CategoryRequestDTO request) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        category.setName(request.getName());

        categoryRepository.save(category);

        return categoryMapper.toResponse(category);
    }

    @Override
    public void delete(Long id) {

        if(!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category not found");
        }

        categoryRepository.deleteById(id);
    }
}