
package com.shoppingcart.shoppingcartapplication.controller;

import com.shoppingcart.shoppingcartapplication.dto.OrderResponse;
import com.shoppingcart.shoppingcartapplication.service.CheckoutService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/checkout")
public class CheckoutController {

    private final CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    // Place order
    @PostMapping
    public ResponseEntity<OrderResponse> checkout() {

        return ResponseEntity.ok(
                checkoutService.checkout()
        );
    }

    // Get order by ID
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrderById(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                checkoutService.getOrderById(orderId)
        );
    }
}
