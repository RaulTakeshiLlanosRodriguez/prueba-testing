package com.microservice.producto_ms.service;

import com.microservice.producto_ms.exception.ResourceNotFoundException;
import com.microservice.producto_ms.model.entity.Category;
import com.microservice.producto_ms.model.entity.Product;
import com.microservice.producto_ms.repository.CategoryRepository;
import com.microservice.producto_ms.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Product> listAll() {
        return (List<Product>) productRepository.findAll();
    }

    @Override
    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Producto", id));
    }

    @Override
    public Product save(Product user) {
        return productRepository.save(user);
    }

    @Override
    public Product update(Product user, Long id) {

        return productRepository.findById(id).map(
                p ->{
                    p.setName(user.getName());
                    p.setPrice(user.getPrice());
                    return productRepository.save(p);
                }).orElseThrow(() -> new ResourceNotFoundException("Producto",id));
    }

    @Override
    public void delete(Long id) {

        if(productRepository.existsById(id)){
            throw new ResourceNotFoundException("Producto", id);
        }

        productRepository.deleteById(id);
    }

    @Override
    public List<Product> findByPriceBetween(BigDecimal priceMin, BigDecimal priceMax) {
        return productRepository.findByPriceBetween(priceMin, priceMax);
    }

    @Override
    public List<Product> findByCategoryId(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }

    @Override
    public Product assingProductToCategory(Long productId, Long categoryId) {

        Product product = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Producto", productId));
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Categoría", categoryId));

        product.setCategory(category);
        return productRepository.save(product);
    }


}
