package com.id.microservice.product.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.id.microservice.product.model.Product;

public interface ProductRepository extends MongoRepository<Product, String>{

}
