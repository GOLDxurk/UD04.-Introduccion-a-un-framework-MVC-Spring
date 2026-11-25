package com.companyname.springapp.web.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.companyname.springapp.business.services.ProductManager;

import javax.validation.Valid;

@Controller
@RequestMapping("/priceincrease.htm")
public class PriceIncreaseFormController {

    private static final Logger logger = LoggerFactory.getLogger(PriceIncreaseFormController.class);

    @Autowired
    private ProductManager productManager;

    @GetMapping
    public String showForm(Model model) {
        model.addAttribute("priceIncrease", new PriceIncrease(15));
        return "priceincrease";
    }

    @PostMapping
    public String onSubmit(@Valid @ModelAttribute("priceIncrease") PriceIncrease priceIncrease,
                           BindingResult result) {
        if (result.hasErrors()) {
            return "priceincrease";
        }
        int increase = priceIncrease.getPercentage();
        logger.info("Increasing prices by " + increase + "%.");
        productManager.increasePrice(increase);
        return "redirect:/hello.htm";
    }
}
