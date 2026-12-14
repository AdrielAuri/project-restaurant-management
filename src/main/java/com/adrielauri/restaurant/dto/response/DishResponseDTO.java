package com.adrielauri.restaurant.dto.response;

import com.adrielauri.restaurant.model.Availability;

import java.math.BigDecimal;

public record DishResponseDTO(

        Long id,
        String dishName,
        String description,
        BigDecimal price,
        Category category,
        Availability availability,
        String imageUrl

) {}
