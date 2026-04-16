package com.secondModule.demo;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PrimeNumberValidator implements ConstraintValidator<PrimeNumber, Integer> {

    @Override
    public void initialize(PrimeNumber annotation) {
        // no setup needed here, but you can read annotation attributes
    }

    @Override
    public boolean isValid(Integer number, ConstraintValidatorContext context) {
        if (number == null) {
            return false;   // null is not prime — or return true if you want @NotNull to handle it
        }
        return isPrime(number);
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;         // 0, 1, negatives are not prime
        if (n == 2) return true;         // 2 is the only even prime
        if (n % 2 == 0) return false;    // eliminate all even numbers

        // check odd divisors from 3 up to √n
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
