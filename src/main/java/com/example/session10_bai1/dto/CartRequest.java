package com.example.session10_bai1.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CartRequest {

    @NotBlank(message = "userId không được rỗng")
    private String userId;

    @NotBlank(message = "productId không được rỗng")
    private String productId;

    @Min(value = 1, message = "quantity phải > 0")
    private Integer quantity;
}