package com.adrielauri.restaurant.dto.response;

import com.adrielauri.restaurant.model.Availability;

import java.math.BigDecimal;

public record DishResponseDTO(

        Long id,
        String dishName,
        String description,
        BigDecimal price,
        Long categoryId,
        String categoryName,
        Availability availability,
        String imageUrl

) {
}
