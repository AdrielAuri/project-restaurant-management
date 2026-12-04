package com.adrielauri.restaurant.mapper;

import com.adrielauri.restaurant.dto.request.PlateRequestDTO;
import com.adrielauri.restaurant.dto.response.PlateResponseDTO;
import com.adrielauri.restaurant.model.Plate;

public class PlateMapper {

    public Plate toEntity(PlateRequestDTO dto) {
        Plate plate = new Plate();

        plate.setPlateName(dto.plateName());
        plate.setDescription(dto.description());
        plate.setPrice(dto.price());
        plate.setCategory(dto.category());
        plate.setAvailability(dto.availability());
        plate.setImageUrl(dto.imageUrl());

        return plate;
    }

    public PlateResponseDTO toResponseDTO(Plate plate) {
        return new PlateResponseDTO(
                plate.getId(),
                plate.getPlateName(),
                plate.getDescription(),
                plate.getPrice(),
                plate.getCategory(),
                plate.getAvailability(),
                plate.getImageUrl()
        );
    }
}

