package com.companyname.springapp.business.services;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.companyname.springapp.business.entities.Product;

class SimpleProductManagerTests {

    private SimpleProductManager productManager;
    private List<Product> products;

    private static final int PRODUCT_COUNT = 2;
    private static final Double CHAIR_PRICE = 20.50;
    private static final String CHAIR_DESCRIPTION = "Chair";
    private static final String TABLE_DESCRIPTION = "Table";
    private static final Double TABLE_PRICE = 150.10;
    private static final int POSITIVE_PRICE_INCREASE = 10;

    @BeforeEach
    void setUp() {
        productManager = new SimpleProductManager();
        products = new ArrayList<>();

        Product product = new Product();
        product.setDescription(CHAIR_DESCRIPTION);
        product.setPrice(CHAIR_PRICE);
        products.add(product);

        product = new Product();
        product.setDescription(TABLE_DESCRIPTION);
        product.setPrice(TABLE_PRICE);
        products.add(product);

        productManager.setProducts(products);
    }

    @Test
    void testGetProductsWithNoProducts() {
        productManager = new SimpleProductManager();
        assertNull(productManager.getProducts());
    }

    @Test
    void testGetProducts() {
        List<Product> products = productManager.getProducts();
        assertNotNull(products);
        assertEquals(PRODUCT_COUNT, products.size());
        assertEquals(CHAIR_DESCRIPTION, products.get(0).getDescription());
        assertEquals(CHAIR_PRICE, products.get(0).getPrice());
        assertEquals(TABLE_DESCRIPTION, products.get(1).getDescription());
        assertEquals(TABLE_PRICE, products.get(1).getPrice());
    }

    @Test
    void testIncreasePriceWithNullListOfProducts() {
        productManager = new SimpleProductManager();
        assertDoesNotThrow(() -> productManager.increasePrice(POSITIVE_PRICE_INCREASE));
    }

    @Test
    void testIncreasePriceWithEmptyListOfProducts() {
        productManager = new SimpleProductManager();
        productManager.setProducts(new ArrayList<>());
        assertDoesNotThrow(() -> productManager.increasePrice(POSITIVE_PRICE_INCREASE));
    }

    @Test
    void testIncreasePriceWithPositivePercentage() {
        productManager.increasePrice(POSITIVE_PRICE_INCREASE);
        assertEquals(22.55, productManager.getProducts().get(0).getPrice(), 0.001);
        assertEquals(165.11, productManager.getProducts().get(1).getPrice(), 0.001);
    }
}
