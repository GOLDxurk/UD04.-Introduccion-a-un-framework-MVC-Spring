package com.companyname.springapp.web.controllers;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

public class PriceIncrease {

    @Min(value = 1)
    @Max(value = 50)
    private int percentage;

    public PriceIncrease() {
    }

    public PriceIncrease(int percentage) {
        this.percentage = percentage;
    }

    public int getPercentage() { return percentage; }
    public void setPercentage(int percentage) { this.percentage = percentage; }
}
