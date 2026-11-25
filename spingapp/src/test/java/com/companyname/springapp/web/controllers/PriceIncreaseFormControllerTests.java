package com.companyname.springapp.web.controllers;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.web.SpringJUnitWebConfig;
import com.companyname.springapp.config.SpringappBusinessConfig;
import com.companyname.springapp.config.SpringappWebConfig;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.ConcurrentModel;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;

import javax.validation.Validation;
import javax.validation.Validator;

@SpringJUnitWebConfig(classes = { SpringappBusinessConfig.class, SpringappWebConfig.class })
@Transactional
class PriceIncreaseFormControllerTests {

    @Autowired
    private PriceIncreaseFormController controller;

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void testShowFormDefaultsTo15Percent() {
        ConcurrentModel model = new ConcurrentModel();
        assertEquals("priceincrease", controller.showForm(model));
        PriceIncrease pi = (PriceIncrease) model.getAttribute("priceIncrease");
        assertEquals(15, pi.getPercentage());
    }

    @Test
    void testValidSubmitRedirects() {
        PriceIncrease pi = new PriceIncrease(10);
        BindingResult result = new BeanPropertyBindingResult(pi, "priceIncrease");
        assertEquals("redirect:/hello.htm", controller.onSubmit(pi, result));
    }

    @Test
    void testInvalidSubmitReturnsForm() {
        PriceIncrease pi = new PriceIncrease(10);
        BindingResult result = new BeanPropertyBindingResult(pi, "priceIncrease");
        result.rejectValue("percentage", "Max");
        assertEquals("priceincrease", controller.onSubmit(pi, result));
    }

    @Test
    void testPercentageRangeValidation() {
        assertTrue(validator.validate(new PriceIncrease(0)).size() == 1);
        assertTrue(validator.validate(new PriceIncrease(51)).size() == 1);
        assertTrue(validator.validate(new PriceIncrease(50)).isEmpty());
        assertTrue(validator.validate(new PriceIncrease(1)).isEmpty());
    }
}
