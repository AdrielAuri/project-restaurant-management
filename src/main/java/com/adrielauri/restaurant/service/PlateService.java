package com.adrielauri.restaurant.service;

import com.adrielauri.restaurant.dto.request.PlateRequestDTO;
import com.adrielauri.restaurant.dto.response.PlateResponseDTO;
import com.adrielauri.restaurant.mapper.PlateMapper;
import com.adrielauri.restaurant.model.Plate;
import com.adrielauri.restaurant.repository.PlateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlateService {

    private final PlateRepository plateRepository;
    private final PlateMapper plateMapper;

    public PlateService(PlateRepository plateRepository, PlateMapper plateMapper) {
        this.plateRepository = plateRepository;
        this.plateMapper = plateMapper;
    }

//    1. stream: transforma a lista em um fluxo de elementos
//    2. map: aplica uma transformação em cada elemento
//    3. plateMapper::toResponseDTO: é uma referência ao metodo que fará essa transformação
//    4. reúne os resultados em uma nova lista

    public List<PlateResponseDTO> listAll() {
        return plateRepository.findAll()
                .stream()
                .map(plateMapper::toResponseDTO)
                .toList();
    }

    public Optional<PlateResponseDTO> findById(Long id) {
        return plateRepository.findById(id)
                .map(plateMapper::toResponseDTO);
    }

    public PlateResponseDTO save(PlateRequestDTO dto) {
        Plate plate = plateMapper.toEntity(dto); // converte para entidade
        Plate plateSaved = plateRepository.save(plate); // persiste no banco de dados
        return plateMapper.toResponseDTO(plateSaved); // converte para dto novamente
    }

    public PlateResponseDTO update(Long id, PlateRequestDTO dto) {
        plateRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Plate not found")
                );

        Plate plate = plateMapper.toEntity(dto);
        plate.setId(id);
        Plate updatedPlate = plateRepository.save(plate);
        return plateMapper.toResponseDTO(updatedPlate);
    }

    public boolean delete(Long id) {
        if (plateRepository.existsById(id)) {
            plateRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
