package com.adrielauri.restaurant.service;

import com.adrielauri.restaurant.model.Plate;
import com.adrielauri.restaurant.repository.PlateRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlateService {

    private final PlateRepository plateRepository;

    public PlateService(PlateRepository plateRepository) {
        this.plateRepository = plateRepository;
    }

    public List<Plate> listAll() {
        return plateRepository.findAll();
    }

    public Optional<Plate> findById(Long id) {
        return plateRepository.findById(id);
    }

    public Plate save(Plate plate) {
        return plateRepository.save(plate);
    }

    public Plate update(@Valid Plate plate) {
        Plate RestaurantUpdate = plateRepository.findById(plate.getId())
                .orElseThrow(() -> new IllegalArgumentException("Restaurante não encontrado."));

        RestaurantUpdate.setPlateName(plate.getPlateName());
        RestaurantUpdate.setDescription(plate.getDescription());
        RestaurantUpdate.setPrice(plate.getPrice());
        RestaurantUpdate.setAvailability(plate.getAvailability());
        RestaurantUpdate.setCategory(plate.getCategory());
        RestaurantUpdate.setImageUrl(plate.getImageUrl());

        return plateRepository.save(RestaurantUpdate);
    }

    public boolean delete(Long id) {
        if (plateRepository.existsById(id)) {
            plateRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
