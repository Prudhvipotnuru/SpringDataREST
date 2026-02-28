package com.prudhvi.springdatarest.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.prudhvi.springdatarest.model.Product;

@RepositoryRestResource(path="products")
public interface ProductRepo extends JpaRepository<Product, Integer>{

}
