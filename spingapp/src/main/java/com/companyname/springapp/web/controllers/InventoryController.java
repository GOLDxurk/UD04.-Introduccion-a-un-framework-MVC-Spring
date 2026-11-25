package com.companyname.springapp.web.controllers;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import com.companyname.springapp.business.services.ProductManager;

@Controller
public class InventoryController {

    private static final Logger logger = LoggerFactory.getLogger(InventoryController.class);

    @Autowired
    private ProductManager productManager;


    @GetMapping("/")
    public String root() {
        return "redirect:/hello.htm";
    }

    @GetMapping("/hello.htm")
    public ModelAndView handleRequest() {
        String now = new Date().toString();
        logger.info("Returning hello view with " + now);

        Map<String, Object> myModel = new HashMap<>();
        myModel.put("now", now);
        myModel.put("products", productManager.getProducts());

        return new ModelAndView("hello", "model", myModel);
    }
}
