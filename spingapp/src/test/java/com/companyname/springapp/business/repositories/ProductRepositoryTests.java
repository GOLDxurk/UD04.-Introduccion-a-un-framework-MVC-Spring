package com.companyname.springapp.business.repositories;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import com.companyname.springapp.config.SpringappBusinessConfig;
import org.springframework.transaction.annotation.Transactional;

import com.companyname.springapp.business.entities.Product;

@SpringJUnitConfig(SpringappBusinessConfig.class)
@Transactional
class ProductRepositoryTests {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testGetProductList() {
        List<Product> products = productRepository.findAll();
        assertEquals(3, products.size());
    }

    @Test
    void testSaveProduct() {
        List<Product> products = productRepository.findAll();
        Product p = products.get(0);
        Double price = p.getPrice();

        p.setPrice(200.12);
        productRepository.save(p);

        List<Product> updated = productRepository.findAll();
        assertEquals(200.12, updated.get(0).getPrice(), 0.001);

        // restaurar valor original
        p.setPrice(price);
        productRepository.save(p);
    }
}
