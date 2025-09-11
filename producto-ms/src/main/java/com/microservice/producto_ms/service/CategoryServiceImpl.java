package com.microservice.producto_ms.service;

import com.microservice.producto_ms.exception.ResourceNotFoundException;
import com.microservice.producto_ms.model.dto.CategoryRequestDto;
import com.microservice.producto_ms.model.entity.Category;
import com.microservice.producto_ms.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> listAll() {
        return (List<Category>) categoryRepository.findAll();
    }

    @Override
    public Category findById(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Categoría", id));
    }

    @Override
    public Category save(Category user) {
        return categoryRepository.save(user);
    }

    @Override
    public Category update(CategoryRequestDto user, Long id) {
        return categoryRepository.findById(id).map(category -> {
            category.setName(user.getName());
            return categoryRepository.save(category);
        }).orElseThrow(() -> new ResourceNotFoundException("Categoría", id));
    }

    @Override
    public void delete(Long id) {

        if (!categoryRepository.existsById(id)){
            throw new ResourceNotFoundException("Categoria",id);
        }

        categoryRepository.deleteById(id);
    }
}
