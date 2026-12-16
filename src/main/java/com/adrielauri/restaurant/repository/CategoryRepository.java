package com.adrielauri.restaurant.repository;

import com.adrielauri.restaurant.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
