package com.ecamarketplace.delivery_service.dto;

import lombok.Data;

/**
 * @author Dusan
 * @date 8/20/2026
 */

@Data
public class DeliveryRequest {
    private String itemId;
    private String deliveryAddress;
}