package com.adrielauri.restaurant.mapper;

import com.adrielauri.restaurant.dto.request.DishRequestDTO;
import com.adrielauri.restaurant.dto.response.DishResponseDTO;
import com.adrielauri.restaurant.exception.CategoryNotFoundException;
import com.adrielauri.restaurant.model.Category;
import com.adrielauri.restaurant.model.Dish;
import com.adrielauri.restaurant.repository.CategoryRepository;
import org.springframework.stereotype.Component;

// essa forma de conversão é a manual, lembre de alterar para bibliotecas que automatizam o processo, como: MapStruct
// informa ao spring que ele deve gerenciar essa classe e permite outras classes receberem essa dependencia pelo construtor
@Component
public class DishMapper {

    private final CategoryRepository categoryRepository;

    public DishMapper(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Dish toEntity(DishRequestDTO dto) {
        Dish dish = new Dish();

        dish.setDishName(dto.dishName());
        dish.setDescription(dto.description());
        dish.setPrice(dto.price());

        Category category = categoryRepository.findById(dto.categoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category not found with Id: " + dto.categoryId()));

        dish.setCategory(category);

        dish.setAvailability(dto.availability());
        dish.setImageUrl(dto.imageUrl());

        return dish;
    }

    public DishResponseDTO toResponseDTO(Dish dish) {
        return new DishResponseDTO(
                dish.getId(),
                dish.getDishName(),
                dish.getDescription(),
                dish.getPrice(),
                dish.getCategory().getId(),
                dish.getCategory().getName(),
                dish.getAvailability(),
                dish.getImageUrl()
        );
    }
}

