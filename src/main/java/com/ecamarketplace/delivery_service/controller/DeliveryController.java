package com.ecamarketplace.delivery_service.controller;

import com.ecamarketplace.delivery_service.dto.DeliveryRequest;
import com.ecamarketplace.delivery_service.entity.Delivery;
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
    public String createDelivery(@RequestBody DeliveryRequest request) {
        return deliveryService.createDelivery(request);
    }

    @GetMapping("/status/{trackingNumber}")
    public Delivery getStatus(@PathVariable String trackingNumber) {
        return deliveryService.getDeliveryStatus(trackingNumber);
    }
}
