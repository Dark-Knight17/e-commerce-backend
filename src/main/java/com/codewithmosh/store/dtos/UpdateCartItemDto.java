package com.codewithmosh.store.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateCartItemDto {
    @NotNull(message = "Quantity must be provided")
    @Min(value = 1, message = "Quantity cannot be less than 1")
    @Max(value = 100, message = "Quantity cannot be greater than 100")
    private int quantity;
}
