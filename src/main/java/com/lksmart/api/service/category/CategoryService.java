package com.lksmart.api.service.category;

import java.util.List;
import com.lksmart.api.dto.category.CategoryRequestDTO;
import com.lksmart.api.dto.category.CategoryResponseDTO;

public interface CategoryService {

    List<CategoryResponseDTO> getAll();

    CategoryResponseDTO getById(Long id);

    CategoryResponseDTO create(CategoryRequestDTO request);

    CategoryResponseDTO update(Long id, CategoryRequestDTO request);

    void delete(Long id);

}
