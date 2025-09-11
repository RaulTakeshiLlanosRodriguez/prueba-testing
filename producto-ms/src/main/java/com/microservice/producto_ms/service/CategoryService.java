package com.microservice.producto_ms.service;

import com.microservice.producto_ms.model.dto.CategoryRequestDto;
import com.microservice.producto_ms.model.entity.Category;

import java.util.List;

public interface CategoryService {

    public List<Category> listAll();

    public Category findById(Long id);

    public Category save(Category user);

    public Category update(CategoryRequestDto user, Long id);
    public void delete(Long id);
}
