package com.koda.kodastore.product.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.koda.kodastore.product.models.Product;
import com.koda.kodastore.product.repositories.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repository;

    public Optional<Product> findById(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("id <= 0");
        }
        return repository.findById(id);
    }
}
