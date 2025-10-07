package com.techdevsimplified.itemavailability.controller;

import com.techdevsimplified.itemavailability.service.ItemAvailabilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class ItemAvailabilityController {
    private final ItemAvailabilityService itemAvailabilityService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public boolean isInStock(@RequestParam String skuCode, @RequestParam Integer quantity) {
        return itemAvailabilityService.isInStock(skuCode, quantity);
    }
}
