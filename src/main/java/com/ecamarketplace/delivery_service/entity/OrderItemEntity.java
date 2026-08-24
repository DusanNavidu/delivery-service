package com.ecamarketplace.delivery_service.entity;

import jakarta.persistence.Embeddable;
import lombok.Data;

/**
 * @author Dusan
 * @date 8/24/2026
 */

@Embeddable
@Data
public class OrderItemEntity {
    private String productId;
    private String title;
    private double price;
    private int quantity;
}
