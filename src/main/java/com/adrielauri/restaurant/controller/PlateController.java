package com.adrielauri.restaurant.controller;

import com.adrielauri.restaurant.dto.request.PlateRequestDTO;
import com.adrielauri.restaurant.dto.response.PlateResponseDTO;
import com.adrielauri.restaurant.model.Plate;
import com.adrielauri.restaurant.service.PlateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/plate")
public class PlateController {


    private final PlateService plateService;

    public PlateController(PlateService plateService) {
        this.plateService = plateService;
    }

    @GetMapping
    public List<Plate> listAll() {
        return plateService.listAll();
    }


    @PostMapping
    public ResponseEntity<PlateResponseDTO> save(@Valid @RequestBody PlateRequestDTO dto) {
        PlateResponseDTO response = plateService.save(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping
    public ResponseEntity<Map<String, Object>> update(@Valid @RequestBody Plate plate) {
        plateService.update(plate);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("message", "Plate updated successfully"));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id) {
        plateService.delete(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("message", "Plate successfully deleted"));
    }
}
