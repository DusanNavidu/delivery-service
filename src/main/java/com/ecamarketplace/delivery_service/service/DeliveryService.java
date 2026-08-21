package com.ecamarketplace.delivery_service.service;

import com.ecamarketplace.delivery_service.dto.DeliveryRequest;
import com.ecamarketplace.delivery_service.entity.Delivery;
import com.ecamarketplace.delivery_service.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * @author Dusan
 * @date 8/20/2026
 */

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepository;

    public String createDelivery(DeliveryRequest request) {
        // අහඹු ට්‍රැකින් නම්බර් එකක් හදනවා
        String trackingNum = "TRK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Delivery delivery = Delivery.builder()
                .orderId(request.getOrderId())
                .deliveryAddress(request.getDeliveryAddress())
                .status("Pending")
                .trackingNumber(trackingNum)
                .build();

        deliveryRepository.save(delivery);
        return "Delivery created successfully! Tracking Number: " + trackingNum;
    }

    public Delivery getDeliveryStatus(String trackingNumber) {
        return deliveryRepository.findByTrackingNumber(trackingNumber);
    }
}
