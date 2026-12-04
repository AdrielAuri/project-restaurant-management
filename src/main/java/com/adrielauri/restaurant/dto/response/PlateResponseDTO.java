package com.adrielauri.restaurant.dto.response;

import com.adrielauri.restaurant.model.Availability;
import com.adrielauri.restaurant.model.Category;

import java.math.BigDecimal;

public record PlateResponseDTO(

        Long id,
        String plateName,
        String description,
        BigDecimal price,
        Category category,
        Availability availability,
        String imageUrl

) {}
