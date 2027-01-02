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

@Service
public class DishService {

    private final DishRepository dishRepository;
    private final DishMapper dishMapper;

    public DishService(DishRepository dishRepository, DishMapper dishMapper) {
        this.dishRepository = dishRepository;
        this.dishMapper = dishMapper;
    }

    public Page<DishResponseDTO> findAll(Pageable pageable) {
        validateSort(pageable);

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

    public Page<DishResponseDTO> findByName(String dishName, Pageable pageable) {
        validateSort(pageable);

        return dishRepository.findByDishNameContainingIgnoreCase(dishName, pageable)
                .map(dishMapper::toResponseDTO);
    }

    public Page<DishResponseDTO> findByCategoryId(Long categoryId, Pageable pageable) {
        validateSort(pageable);

        return dishRepository.findByCategory_Id(categoryId, pageable)
                .map(dishMapper::toResponseDTO);
    }

    public Page<DishResponseDTO> findByAvailability(Availability availability, Pageable pageable) {
        validateSort(pageable);

        return dishRepository.findByAvailability(availability, pageable)
                .map(dishMapper::toResponseDTO);
    }

    private void validateSort(Pageable pageable) {

        for (Sort.Order order : pageable.getSort()) {

            String property = order.getProperty();

            if (!"price".equals(property) && !"dishName".equals(property)) {
                throw new InvalidSortParameterException(
                        "Invalid sorting field: " + property
                );
            }
        }
    }
}
