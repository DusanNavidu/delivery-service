package com.ecamarketplace.delivery_service.entity;

import com.ecamarketplace.delivery_service.enums.DeliveryStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

/**
 * @author Dusan
 * @date 8/24/2026
 */

@Entity
@Table(name = "delivery_orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerEmail;
    private String customerName;
    private String address;
    private String city;
    private String phone;
    private double totalAmount;
    private String orderDate;

    @Enumerated(EnumType.STRING)
    private DeliveryStatus status;

    @Column(unique = true)
    private String trackingNumber;

    @ElementCollection
    @CollectionTable(name = "order_items", joinColumns = @JoinColumn(name = "order_id"))
    private List<OrderItemEntity> items;
}
