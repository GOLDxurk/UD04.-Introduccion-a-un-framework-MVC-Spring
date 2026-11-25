package com.companyname.springapp.business.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.companyname.springapp.business.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
