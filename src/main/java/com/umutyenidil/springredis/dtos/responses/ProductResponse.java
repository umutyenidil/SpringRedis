package com.umutyenidil.springredis.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponse implements Serializable {
    private String id;
    private String name;
    private String description;
    private Integer quantity;
    private Double price;
}