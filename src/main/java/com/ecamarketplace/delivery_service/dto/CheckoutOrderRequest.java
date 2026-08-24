package com.ecamarketplace.delivery_service.dto;

import lombok.Data;

import java.util.List;

/**
 * @author Dusan
 * @date 8/24/2026
 */

@Data
public class CheckoutOrderRequest {
    private String customerEmail;
    private String customerName;
    private String address;
    private String city;
    private String phone;
    private double totalAmount;
    private String orderDate;
    private List<OrderItem> items;

    @Data
    public static class OrderItem {
        private String productId;
        private String title;
        private double price;
        private int quantity;
    }
}
