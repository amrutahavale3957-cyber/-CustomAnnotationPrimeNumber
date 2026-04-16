package com.secondModule.demo;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/api/numbers")
    @Validated
    public class NumberController {

        @PostMapping("/check")
        public ResponseEntity<String> checkPrime(@Valid @RequestBody NumberRequest request) {
            return ResponseEntity.ok(request.getNumber() + " is a prime number!");
        }

        // Works on method parameters too
        @GetMapping("/check/{number}")
        public ResponseEntity<String> checkPrimeParam(
                @PrimeNumber(message = "Path variable must be prime")
                @PathVariable Integer number) {
            return ResponseEntity.ok(number + " is prime!");
        }
    }

