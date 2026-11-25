package com.companyname.springapp.business.entities;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductTests {

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product();
    }

    @Test
    void testSetAndGetDescription() {
        assertNull(product.getDescription());
        product.setDescription("aDescription");
        assertEquals("aDescription", product.getDescription());
    }

    @Test
    void testSetAndGetPrice() {
        product.setPrice(100.00);
        assertEquals(100.00, product.getPrice(), 0);
    }
}
