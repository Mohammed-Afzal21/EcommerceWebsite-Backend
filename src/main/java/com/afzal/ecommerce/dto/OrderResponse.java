package com.afzal.ecommerce.dto;

import java.math.BigDecimal;
import java.util.List;

public class OrderResponse {

    private Long orderId;
    private BigDecimal totalAmount;
    private String customerName;
    private List<OrderItemResponse> items;
    private String status;

    public OrderResponse(
            Long orderId,
            BigDecimal totalAmount,
            String customerName,
            List<OrderItemResponse> items,
            String status) {

        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.customerName = customerName;
        this.items = items;
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<OrderItemResponse> getItems() {
        return items;
    }
    public String getStatus() {
        return status;
    }

    public static class OrderItemResponse {

        private String productName;
        private Integer quantity;
        private BigDecimal price;

        public OrderItemResponse(String productName, Integer quantity, BigDecimal price) {
            this.productName = productName;
            this.quantity = quantity;
            this.price = price;
        }

        public String getProductName() {
            return productName;
        }

        public Integer getQuantity() {
            return quantity;
        }

        public BigDecimal getPrice() {
            return price;
        }
    }
}