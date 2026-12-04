package com.adrielauri.restaurant.dto.request;

import com.adrielauri.restaurant.model.Availability;
import com.adrielauri.restaurant.model.Category;

import java.math.BigDecimal;

public record PlateRequestDTO(

        String plateName,
        String description,
        BigDecimal price,
        Category category,
        Availability availability,
        String imageUrl

) {}
