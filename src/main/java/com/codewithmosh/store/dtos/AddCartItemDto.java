package com.codewithmosh.store.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddCartItemDto {
    @NotNull(message = "Product ID cannot be null")
    private Long productId;
}
