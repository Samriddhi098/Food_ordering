package com.example.foodie.controller;


import com.example.foodie.Entity.CartItem;
import com.example.foodie.Service.CartService;
import com.example.foodie.dto.AddToCartRequest;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;
    public CartController(CartService cartService) { this.cartService = cartService; }

    @PostMapping("/add/{pizzaId}")
    public CartItem add(@PathVariable Long pizzaId,
                        @RequestBody @Valid AddToCartRequest req,
                        Authentication authentication) {
        String username = authentication.getName();
        return cartService.addToCart(username, pizzaId, req.getQuantity());
    }

        @GetMapping
        public List<CartItem> list(Authentication authentication) {
            String username = authentication.getName();
            return cartService.list(username);
        }

        @DeleteMapping("/remove/{pizzaId}")
        public void remove(@PathVariable Long pizzaId, Authentication authentication) {
            String username = authentication.getName();
            cartService.removeOne(username, pizzaId);
        }
    }


