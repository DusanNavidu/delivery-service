package com.ecamarketplace.delivery_service.entity;
import com.ecamarketplace.delivery_service.enums.DeliveryStatus;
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

    private String itemId;

    private String customerEmail;

    private String deliveryAddress;

    @Enumerated(EnumType.STRING)
    private DeliveryStatus status;

    @Column(unique = true)
    private String trackingNumber;
}
