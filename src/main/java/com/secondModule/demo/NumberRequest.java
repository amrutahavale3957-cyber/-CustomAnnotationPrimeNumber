package com.secondModule.demo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class NumberRequest {

    @NotNull(message = "Number cannot be null")
    @Positive(message = "Number must be positive")
    @PrimeNumber(message = "Please provide a prime number")   // your custom annotation
    private Integer number;

    // getters & setters
    public Integer getNumber() { return number; }
    public void setNumber(Integer number) { this.number = number; }
}

