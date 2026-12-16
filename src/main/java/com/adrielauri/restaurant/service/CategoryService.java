package com.adrielauri.restaurant.service;

import com.adrielauri.restaurant.dto.request.CategoryRequestDTO;
import com.adrielauri.restaurant.dto.response.CategoryResponseDTO;
import com.adrielauri.restaurant.exception.CategoryNotFoundException;
import com.adrielauri.restaurant.mapper.CategoryMapper;
import com.adrielauri.restaurant.model.Category;
import com.adrielauri.restaurant.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    public List<CategoryResponseDTO> listAll() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toResponseDTO)
                .toList();
    }

    public CategoryResponseDTO findById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new CategoryNotFoundException("Category not found with id: " + id)
                );
        return categoryMapper.toResponseDTO(category);
    }

    public CategoryResponseDTO save(CategoryRequestDTO dto) {
        Category category = categoryMapper.toEntity(dto);
        Category categorySaved = categoryRepository.save(category);
        return categoryMapper.toResponseDTO(categorySaved);
    }

    public CategoryResponseDTO update(Long id, CategoryRequestDTO dto) {
        categoryRepository.findById(id)
                .orElseThrow(() ->
                        new CategoryNotFoundException("Category not found with id: " + id)
                );
        Category category = categoryMapper.toEntity(dto);
        category.setId(id);
        Category updateCategory = categoryRepository.save(category);
        return categoryMapper.toResponseDTO(updateCategory);
    }

    public void delete(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                    new CategoryNotFoundException("Category not found with id: " + id)
                );
        categoryRepository.delete(category);
    }

}
