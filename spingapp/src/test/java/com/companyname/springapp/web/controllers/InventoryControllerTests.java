package com.companyname.springapp.web.controllers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.web.SpringJUnitWebConfig;
import com.companyname.springapp.config.SpringappBusinessConfig;
import com.companyname.springapp.config.SpringappWebConfig;
import org.springframework.web.servlet.ModelAndView;

@SpringJUnitWebConfig(classes = { SpringappBusinessConfig.class, SpringappWebConfig.class })
class InventoryControllerTests {

    @Autowired
    private InventoryController controller;

    @Test
    void testHandleRequestView() {
        ModelAndView modelAndView = controller.handleRequest();
        assertEquals("hello", modelAndView.getViewName());
        assertNotNull(modelAndView.getModel());

        @SuppressWarnings("unchecked")
        Map<String, Object> modelMap = (Map<String, Object>) modelAndView.getModel().get("model");
        assertNotNull(modelMap.get("now"));
        assertTrue(((List<?>) modelMap.get("products")).size() > 0);
    }

    @Test
    void testRootRedirects() {
        assertEquals("redirect:/hello.htm", controller.root());
    }
}
