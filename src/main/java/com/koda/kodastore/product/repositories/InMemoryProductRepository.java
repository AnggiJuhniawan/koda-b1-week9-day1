package com.koda.kodastore.product.repositories;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.koda.kodastore.product.models.Product;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Repository
public class InMemoryProductRepository implements ProductRepository {
    private static final Logger log = LoggerFactory.getLogger(InMemoryProductRepository.class);

    private final ConcurrentMap<Long, Product> products = new ConcurrentHashMap<>(
            Map.of(
                    1L, new Product(1L, "Keyboard", new BigDecimal("30000"), 5),
                    2L, new Product(2L, "Mouse", new BigDecimal("20000"), 55),
                    3L, new Product(3L, "Camera", new BigDecimal("10000"), 15)));

    @PostConstruct
    void initSeedData() {
        log.info("Product repository initialized with {} products", products.size());
    }

    @PreDestroy
    public void shutdown() {
        log.info("Product repository shutting down");
    }

    @Override
    public Optional<Product> findById(long id) {
        return Optional.ofNullable(products.get(id));
    }

    @Override
    public boolean insertIfAbsent(Product product) {
        return products.putIfAbsent(product.id(), product) == null;
    }
}
