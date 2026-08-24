package com.ecamarketplace.delivery_service.controller;

import com.ecamarketplace.delivery_service.dto.CheckoutOrderRequest;
import com.ecamarketplace.delivery_service.entity.DeliveryOrder;
import com.ecamarketplace.delivery_service.enums.DeliveryStatus;
import com.ecamarketplace.delivery_service.service.DeliveryOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Dusan
 * @date 8/24/2026
 */

@RestController
@RequestMapping("/delivery")
public class DeliveryOrderController {

    @Autowired
    private DeliveryOrderService service;

    @PostMapping("/place")
    public ResponseEntity<String> placeOrder(@RequestBody CheckoutOrderRequest request) {
        try {
            String trackingNo = service.placeOrder(request);
            System.out.println("Order Placed Successfully! Tracking No: " + trackingNo);
            return ResponseEntity.ok("Order placed and sent to delivery queue! Tracking No: " + trackingNo);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/my-orders/{email}")
    public ResponseEntity<List<DeliveryOrder>> getMyOrders(@PathVariable String email) {
        return ResponseEntity.ok(service.getMyOrders(email));
    }

    @GetMapping("/all")
    public ResponseEntity<List<DeliveryOrder>> getAllOrders() {
        return ResponseEntity.ok(service.getAllOrders());
    }

    @PutMapping("/update/{trackingNumber}")
    public ResponseEntity<String> updateOrderStatus(@PathVariable String trackingNumber,
                                                    @RequestParam DeliveryStatus status) {
        try {
            String result = service.updateOrderStatus(trackingNumber, status);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to update status: " + e.getMessage());
        }
    }
}
