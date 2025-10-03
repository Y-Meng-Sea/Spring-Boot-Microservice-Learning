package com.example.productservice.service;

import com.example.productservice.model.ProductRequest;
import com.example.productservice.model.ProductResponse;

import java.util.List;

public interface ProductService {

    Long addProduct(ProductRequest productRequest);

    List<ProductResponse> getAllProduct();

    ProductResponse getProductById(Long id);

    void reduceQuantity(Long productId, Long quantity);
}
