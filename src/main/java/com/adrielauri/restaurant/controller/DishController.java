package com.adrielauri.restaurant.controller;

import com.adrielauri.restaurant.dto.request.DishRequestDTO;
import com.adrielauri.restaurant.dto.response.DishResponseDTO;
import com.adrielauri.restaurant.service.DishService;
import jakarta.validation.Valid;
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
    public List<DishResponseDTO> listAll() {
        return dishService.listAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DishResponseDTO> findById(@PathVariable Long id) {

        return dishService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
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
        boolean delete = dishService.delete(id);

        if (!delete) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
