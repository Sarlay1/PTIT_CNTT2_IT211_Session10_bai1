package com.example.session10_bai1.controller;

import com.example.session10_bai1.dto.CartRequest;
import com.example.session10_bai1.entity.CartItem;
import com.example.session10_bai1.service.CartService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@Slf4j
public class CartController {

    private final CartService service;

    public CartController(
            CartService service
    ) {
        this.service = service;
    }

    @PostMapping("/add")
    public CartItem add(
            @Valid
            @RequestBody
            CartRequest request
    ) {

        log.info(
                "Received add cart request"
        );

        return service.addToCart(request);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(
            @PathVariable String userId
    ) {

        log.info(
                "Received get cart request userId={}",
                userId
        );

        return service.getCart(userId);
    }

    @GetMapping
    public List<CartItem> getAll() {

        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ) {

        service.delete(id);
    }
}