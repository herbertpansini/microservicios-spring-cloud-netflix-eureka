package com.andres.springcloud.msvc.products.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.andres.springcloud.msvc.products.entities.Product;
import com.andres.springcloud.msvc.products.repositories.ProductRepository;
import com.andres.springcloud.msvc.products.services.ProductService;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {
    
    private final ProductRepository productRepository;
    private final Environment environment;

    public ProductServiceImpl(ProductRepository productRepository, Environment environment) {
        this.productRepository = productRepository;
        this.environment = environment;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return ((List<Product>) this.productRepository.findAll()).stream().map(product -> {
            product.setPort(Integer.parseInt(this.environment.getProperty("local.server.port")));
            return product;
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> findById(long id) {
        return this.productRepository.findById(id).map(product -> {
            product.setPort(Integer.parseInt(this.environment.getProperty("local.server.port")));
            return product;
        });
    }
}
