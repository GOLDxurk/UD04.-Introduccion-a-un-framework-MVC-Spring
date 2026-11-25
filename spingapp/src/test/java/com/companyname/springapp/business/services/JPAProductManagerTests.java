package com.companyname.springapp.business.services;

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
class JPAProductManagerTests {

    @Autowired
    private ProductManager productManager;

    @Test
    void testGetProducts() {
        assertEquals(3, productManager.getProducts().size());
    }

    @Test
    void testIncreasePrice() {
        List<Product> before = productManager.getProducts();
        double lampPrice = before.get(0).getPrice();
        productManager.increasePrice(10);
        assertEquals(lampPrice * 1.10, productManager.getProducts().get(0).getPrice(), 0.001);
    }
}
