package com.adrielauri.restaurant.mapper;

import com.adrielauri.restaurant.dto.request.PlateRequestDTO;
import com.adrielauri.restaurant.dto.response.PlateResponseDTO;
import com.adrielauri.restaurant.model.Plate;
import org.springframework.stereotype.Component;

// essa forma de conversão é a manual, lembre de alterar para bibliotecas que automatizam o processo, como: MapStruct

@Component // informa ao spring que ele deve gerenciar essa classe e permite outras classes receberem essa dependencia pelo construtor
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

