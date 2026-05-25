package com.example.session10_bai1.service;

import com.example.session10_bai1.dto.CartRequest;
import com.example.session10_bai1.entity.CartItem;
import com.example.session10_bai1.repository.CartItemRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class CartService {

    private final CartItemRepository repository;

    public CartService(
            CartItemRepository repository
    ) {
        this.repository = repository;
    }

    public CartItem addToCart(
            CartRequest request
    ) {

        log.info(
                "Add cart request userId={} productId={} quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        CartItem item =
                repository
                        .findByUserIdAndProductId(
                                request.getUserId(),
                                request.getProductId()
                        )
                        .orElse(null);

        if (item != null) {

            item.setQuantity(
                    item.getQuantity()
                            + request.getQuantity()
            );

            log.info(
                    "Updated quantity productId={} newQuantity={}",
                    item.getProductId(),
                    item.getQuantity()
            );

        } else {

            item = new CartItem(
                    null,
                    request.getUserId(),
                    request.getProductId(),
                    request.getQuantity()
            );

            log.info(
                    "Created new cart item productId={}",
                    request.getProductId()
            );
        }

        return repository.save(item);
    }

    public List<CartItem> getCart(
            String userId
    ) {

        log.info(
                "Get cart by userId={}",
                userId
        );

        return repository.findByUserId(userId);
    }

    public List<CartItem> getAll() {

        log.info("Get all cart items");

        return repository.findAll();
    }

    public void delete(Long id) {

        log.warn(
                "Delete cart item id={}",
                id
        );

        repository.deleteById(id);
    }
}