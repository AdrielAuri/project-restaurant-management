package com.adrielauri.restaurant.repository;

import com.adrielauri.restaurant.model.Availability;
import com.adrielauri.restaurant.model.Dish;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface DishRepository extends JpaRepository<Dish, Long> {

    List<Dish> findByDishNameContainingIgnoreCase(String dishName);

    List<Dish> findByCategory_Id(Long categoryId);

    List<Dish> findByAvailability(Availability availability);

}
