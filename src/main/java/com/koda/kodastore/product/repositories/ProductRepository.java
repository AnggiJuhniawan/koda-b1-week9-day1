package com.koda.kodastore.product.repositories;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.koda.kodastore.product.models.Product;

@Repository
public interface ProductRepository {
    Optional<Product> findById(long id);

    boolean insertIfAbsent(Product product);
}
