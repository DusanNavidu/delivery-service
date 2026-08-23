package com.ecamarketplace.delivery_service.controller;

import com.ecamarketplace.delivery_service.dto.DeliveryRequest;
import com.ecamarketplace.delivery_service.entity.Delivery;
import com.ecamarketplace.delivery_service.enums.DeliveryStatus;
import com.ecamarketplace.delivery_service.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author Dusan
 * @date 8/20/2026
 */

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    @PostMapping("/create")
    public String createDelivery(@RequestBody DeliveryRequest request,
                                 @RequestHeader("X-Auth-Email") String customerEmail) {
        String trackingNo = deliveryService.createDelivery(request, customerEmail);
        return "Delivery created successfully! Your Tracking Number is: " + trackingNo;
    }

    @GetMapping("/track/{trackingNumber}")
    public Delivery trackDelivery(@PathVariable String trackingNumber) {
        return deliveryService.getDeliveryByTrackingNumber(trackingNumber);
    }

    @PutMapping("/update/{trackingNumber}")
    public String updateDeliveryStatus(@PathVariable String trackingNumber,
                                       @RequestParam DeliveryStatus status) {
        return deliveryService.updateStatus(trackingNumber, status);
    }
}
