package com.codewithmosh.store.dtos;

import com.codewithmosh.store.entities.OrderItem;
import com.codewithmosh.store.entities.OrderStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class OrderDto {
    private long id;
    private OrderStatus status;
    private LocalDateTime createdAt;
    private List<OrderItemDto> orderItems = new ArrayList<>();
    private BigDecimal totalPrice = BigDecimal.ZERO;
}
