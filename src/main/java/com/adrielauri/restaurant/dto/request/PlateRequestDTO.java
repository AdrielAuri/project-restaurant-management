package com.adrielauri.restaurant.dto.request;

import com.adrielauri.restaurant.model.Availability;
import com.adrielauri.restaurant.model.Category;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.hibernate.validator.constraints.URL;

import java.math.BigDecimal;

public record PlateRequestDTO(

        @NotBlank(message = "Plate name is required")
        String plateName,

        @NotBlank(message = "Description is required")
        String description,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be greater than zero")
        @Digits(integer = 8, fraction = 2,
                message = "Price must have up to 8 integer digits and 2 decimal places")
        BigDecimal price,

        @NotNull(message = "Category is required")
        Category category,

        @NotNull(message = "Availability is required")
        Availability availability,

        @NotBlank(message = "Image URL is required")
        @URL(message = "Please provide a valid URL")
        String imageUrl

) {
}
