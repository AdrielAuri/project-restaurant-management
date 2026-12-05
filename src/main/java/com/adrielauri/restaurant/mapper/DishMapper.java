package com.adrielauri.restaurant.mapper;

import com.adrielauri.restaurant.dto.request.DishRequestDTO;
import com.adrielauri.restaurant.dto.response.DishResponseDTO;
import com.adrielauri.restaurant.model.Dish;
import org.springframework.stereotype.Component;

// essa forma de conversão é a manual, lembre de alterar para bibliotecas que automatizam o processo, como: MapStruct
// informa ao spring que ele deve gerenciar essa classe e permite outras classes receberem essa dependencia pelo construtor
@Component
public class DishMapper {

    public Dish toEntity(DishRequestDTO dto) {
        Dish dish = new Dish();

        dish.setDishName(dto.dishName());
        dish.setDescription(dto.description());
        dish.setPrice(dto.price());
        dish.setCategory(dto.category());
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
                dish.getCategory(),
                dish.getAvailability(),
                dish.getImageUrl()
        );
    }
}

