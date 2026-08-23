package com.ecamarketplace.delivery_service.service;

import com.ecamarketplace.delivery_service.dto.DeliveryRequest;
import com.ecamarketplace.delivery_service.entity.Delivery;
import com.ecamarketplace.delivery_service.enums.DeliveryStatus;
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

    public String createDelivery(DeliveryRequest request, String customerEmail) {

        String uniqueId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String trackingNumber = "TRK-" + uniqueId;

        Delivery delivery = Delivery.builder()
                .itemId(request.getItemId())
                .customerEmail(customerEmail)
                .deliveryAddress(request.getDeliveryAddress())
                .status(DeliveryStatus.PENDING)
                .trackingNumber(trackingNumber)
                .build();

        deliveryRepository.save(delivery);
        return trackingNumber;
    }

    public Delivery getDeliveryByTrackingNumber(String trackingNumber) {
        return deliveryRepository.findByTrackingNumber(trackingNumber)
                .orElseThrow(() -> new RuntimeException("Delivery not found for Tracking Number: " + trackingNumber));
    }

    public String updateStatus(String trackingNumber, DeliveryStatus status) {
        Delivery delivery = getDeliveryByTrackingNumber(trackingNumber);
        delivery.setStatus(status);
        deliveryRepository.save(delivery);
        return "Status updated to: " + status;
    }
}
