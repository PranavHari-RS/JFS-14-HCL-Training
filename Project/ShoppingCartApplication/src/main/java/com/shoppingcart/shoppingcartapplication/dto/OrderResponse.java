
package com.shoppingcart.shoppingcartapplication.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderResponse {

    private Long orderId;
    private BigDecimal totalAmount;
    private String status;
    private LocalDateTime createdAt;
    private List<CartItemResponse> items;

    public OrderResponse() {
    }

    public OrderResponse(Long orderId, BigDecimal totalAmount,
                         String status, LocalDateTime createdAt,
                         List<CartItemResponse> items) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.status = status;
        this.createdAt = createdAt;
        this.items = items;
    }

    public Long getOrderId() {
        return orderId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<CartItemResponse> getItems() {
        return items;
    }
}
