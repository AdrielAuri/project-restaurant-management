package com.adrielauri.restaurant.mapper;

import com.adrielauri.restaurant.dto.request.CategoryRequestDTO;
import com.adrielauri.restaurant.dto.response.CategoryResponseDTO;
import com.adrielauri.restaurant.model.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequestDTO dto) {
        Category category = new Category();

        category.setName(dto.name());
        category.setDescription(dto.description());

        return category;
    }

    public CategoryResponseDTO toResponseDTO(Category category) {

        return new CategoryResponseDTO(
                category.getId(),
                category.getName(),
                category.getDescription()
        );

    }

}
