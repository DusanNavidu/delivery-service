package com.ecamarketplace.delivery_service.entity;
import jakarta.persistence.*;
import lombok.*;

/**
 * @author Dusan
 * @date 8/20/2026
 */

@Entity
@Table(name = "deliveries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderId;

    private String deliveryAddress;

    private String status; // Pending, Shipped, Delivered

    private String trackingNumber;
}
