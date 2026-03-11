package com.lksmart.api.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.lksmart.api.dto.category.CategoryRequestDTO;
import com.lksmart.api.dto.category.CategoryResponseDTO;
import com.lksmart.api.entity.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    @Mapping(target = "id", ignore = true)
    Category toEntity(CategoryRequestDTO request);

    CategoryResponseDTO toResponse(Category category);

    List<CategoryResponseDTO> toResponseList(List<Category> categories);
}
