package com.microservice.producto_ms.repository;

import com.microservice.producto_ms.model.entity.Category;
import org.springframework.data.repository.CrudRepository;

public interface CategoryRepository extends CrudRepository<Category, Long> {
    boolean existsByNameIgnoreCase(String name);
}
