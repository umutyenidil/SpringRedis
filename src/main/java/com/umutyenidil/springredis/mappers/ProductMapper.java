package com.umutyenidil.springredis.mappers;

import com.umutyenidil.springredis.dtos.requests.ProductCreateRequest;
import com.umutyenidil.springredis.dtos.responses.ProductResponse;
import com.umutyenidil.springredis.entities.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ProductMapper {

    public Product toProduct(ProductCreateRequest request) {
       return Product.builder()
               .name(request.name())
               .description(request.description())
               .price(BigDecimal.valueOf(request.price()))
               .quantity(request.quantity())
               .build();
    }

    public ProductResponse toProductResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId().toString())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice().doubleValue())
                .quantity(product.getQuantity())
                .build();
    }
}
