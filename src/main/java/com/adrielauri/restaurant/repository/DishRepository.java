package com.adrielauri.restaurant.repository;

import com.adrielauri.restaurant.model.Availability;
import com.adrielauri.restaurant.model.Dish;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DishRepository extends JpaRepository<Dish, Long> {

    Page<Dish> findByDishNameContainingIgnoreCase(String dishName, Pageable pageable);

    Page<Dish> findByCategory_Id(Long categoryId, Pageable pageable);

    Page<Dish> findByAvailability(Availability availability, Pageable pageable);

}
