package com.adrielauri.restaurant.service;

import com.adrielauri.restaurant.dto.request.DishRequestDTO;
import com.adrielauri.restaurant.dto.response.DishResponseDTO;
import com.adrielauri.restaurant.exception.DishNotFoundException;
import com.adrielauri.restaurant.exception.InvalidSortParameterException;
import com.adrielauri.restaurant.mapper.DishMapper;
import com.adrielauri.restaurant.model.Availability;
import com.adrielauri.restaurant.model.Dish;
import com.adrielauri.restaurant.repository.DishRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishService {

    private final DishRepository dishRepository;
    private final DishMapper dishMapper;

    public DishService(DishRepository dishRepository, DishMapper dishMapper) {
        this.dishRepository = dishRepository;
        this.dishMapper = dishMapper;
    }

//    1. stream: transforma a lista em um fluxo de elementos
//    2. map: aplica uma conversão em cada elemento
//    3. plateMapper::toResponseDTO: é uma referência ao metodo que fará essa transformação
//    4. reúne os resultados em uma nova lista

    public Page<DishResponseDTO> findAll(Pageable pageable) {
        return dishRepository.findAll(pageable)
                .map(dishMapper::toResponseDTO);
    }

    public DishResponseDTO findById(Long id) {
        Dish dish = dishRepository.findById(id)
                .orElseThrow(() ->
                        new DishNotFoundException("Dish not found with id: " + id)
                );
        return dishMapper.toResponseDTO(dish);
    }

    public DishResponseDTO save(DishRequestDTO dto) {
        Dish dish = dishMapper.toEntity(dto); // converte para entidade
        Dish dishSaved = dishRepository.save(dish); // persiste no banco de dados
        return dishMapper.toResponseDTO(dishSaved); // converte para dto novamente
    }

    public DishResponseDTO update(Long id, DishRequestDTO dto) {
        dishRepository.findById(id)
                .orElseThrow(() ->
                        new DishNotFoundException("Dish not found with id: " + id)
                );

        Dish dish = dishMapper.toEntity(dto);
        dish.setId(id);
        Dish updatedDish = dishRepository.save(dish);
        return dishMapper.toResponseDTO(updatedDish);
    }

    public void delete(Long id) {
        Dish dish = dishRepository.findById(id)
                .orElseThrow(() ->
                        new DishNotFoundException("Dish not found with id: " + id)
                );

        dishRepository.delete(dish);
    }

    public List<DishResponseDTO> findByName(String dishName) {
        List<DishResponseDTO> dishes = dishRepository.findByDishNameContainingIgnoreCase(dishName)
                .stream()
                .map(dishMapper::toResponseDTO)
                .toList();
        return dishes;
    }

    public List<DishResponseDTO> findByCategoryId(Long categoryId) {
        List<DishResponseDTO> dishes = dishRepository.findByCategory_Id(categoryId)
                .stream()
                .map(dishMapper::toResponseDTO)
                .toList();
        return dishes;
    }

    public List<DishResponseDTO> findByAvailability(Availability availability) {
        List<DishResponseDTO> dishes = dishRepository.findByAvailability(availability)
                .stream()
                .map(dishMapper::toResponseDTO)
                .toList();
        return dishes;
    }

    public List<DishResponseDTO> findAllSorted(String sortBy, String direction) {

        if (!"price".equals(sortBy) && !"dishName".equals(sortBy)) {
            throw new InvalidSortParameterException("Invalid sorting field: " + sortBy);
        }

        if (!"ASC".equalsIgnoreCase(direction) &&
                !"DESC".equalsIgnoreCase(direction)) {
            throw new InvalidSortParameterException("Invalid sorting direction: " + direction);
        }

        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return dishRepository.findAll(sort)
                .stream()
                .map(dishMapper::toResponseDTO)
                .toList();
    }



}
