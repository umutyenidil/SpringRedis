package com.umutyenidil.springredis.services;

import com.umutyenidil.springredis.dtos.requests.ProductCreateRequest;
import com.umutyenidil.springredis.dtos.responses.ProductResponse;
import com.umutyenidil.springredis.entities.Product;
import com.umutyenidil.springredis.mappers.ProductMapper;
import com.umutyenidil.springredis.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Cacheable("products")
    public List<ProductResponse> getAllProduct() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toProductResponse)
                .toList();
    }

    @CacheEvict(value = "products", allEntries = true)
    public Product createProduct(ProductCreateRequest request) {
        var product = productMapper.toProduct(request);
        return productRepository.save(product);
    }
}