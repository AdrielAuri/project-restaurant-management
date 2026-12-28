package com.adrielauri.restaurant.controller;

import com.adrielauri.restaurant.dto.request.DishRequestDTO;
import com.adrielauri.restaurant.dto.response.DishResponseDTO;
import com.adrielauri.restaurant.model.Availability;
import com.adrielauri.restaurant.service.DishService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*") // Usado apenas para desenvolvimento. Será restringido futuramente.
@RestController
@RequestMapping("/dish")
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping
    public Page<DishResponseDTO> findAll(Pageable pageable) {
        return dishService.findAll(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DishResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(dishService.findById(id));
    }

    @GetMapping("/search")
    public List<DishResponseDTO> findByName(@RequestParam String name) {
        return dishService.findByName(name);
    }

    @GetMapping("/category/{categoryId}")
    public List<DishResponseDTO> findByCategoryId(@PathVariable Long categoryId) {
        return dishService.findByCategoryId(categoryId);
    }

    @GetMapping("/availability/{availability}")
    public List<DishResponseDTO> findByAvailability(@PathVariable Availability availability) {
        return dishService.findByAvailability(availability);
    }

    @GetMapping("/sort")
    public List<DishResponseDTO> findAllSorted(
            @RequestParam(defaultValue = "dishName") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {
        return dishService.findAllSorted(sortBy, direction);
    }

    @PostMapping
    public ResponseEntity<DishResponseDTO> save(@Valid @RequestBody DishRequestDTO dto) {
        DishResponseDTO response = dishService.save(dto);
        return ResponseEntity.status(201).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DishResponseDTO> update(@PathVariable Long id,
                                                  @Valid @RequestBody DishRequestDTO dto) {
        DishResponseDTO response = dishService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        dishService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
