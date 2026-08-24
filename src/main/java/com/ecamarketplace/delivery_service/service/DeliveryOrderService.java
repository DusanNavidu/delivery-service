package com.ecamarketplace.delivery_service.service;

import com.ecamarketplace.delivery_service.dto.CheckoutOrderRequest;
import com.ecamarketplace.delivery_service.entity.DeliveryOrder;
import com.ecamarketplace.delivery_service.entity.OrderItemEntity;
import com.ecamarketplace.delivery_service.enums.DeliveryStatus;
import com.ecamarketplace.delivery_service.repository.DeliveryOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author Dusan
 * @date 8/24/2026
 */

@Service
public class DeliveryOrderService {

    @Autowired
    private DeliveryOrderRepository repository;

    public String placeOrder(CheckoutOrderRequest request) {
        String trackingNumber = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        List<OrderItemEntity> orderItems = request.getItems().stream().map(item -> {
            OrderItemEntity entity = new OrderItemEntity();
            entity.setProductId(item.getProductId());
            entity.setTitle(item.getTitle());
            entity.setPrice(item.getPrice());
            entity.setQuantity(item.getQuantity());
            return entity;
        }).collect(Collectors.toList());

        DeliveryOrder order = DeliveryOrder.builder()
                .customerEmail(request.getCustomerEmail())
                .customerName(request.getCustomerName())
                .address(request.getAddress())
                .city(request.getCity())
                .phone(request.getPhone())
                .totalAmount(request.getTotalAmount())
                .orderDate(request.getOrderDate())
                .status(DeliveryStatus.PENDING)
                .trackingNumber(trackingNumber)
                .items(orderItems)
                .build();

        repository.save(order);
        return trackingNumber;
    }

    public List<DeliveryOrder> getMyOrders(String email) {
        return repository.findByCustomerEmailOrderByIdDesc(email);
    }

    public List<DeliveryOrder> getAllOrders() {
        return repository.findAll();
    }

    public String updateOrderStatus(String trackingNumber, DeliveryStatus status) {
        DeliveryOrder order = repository.findByTrackingNumber(trackingNumber)
                .orElseThrow(() -> new RuntimeException("Order not found for Tracking Number: " + trackingNumber));

        order.setStatus(status);
        repository.save(order);
        return "Status successfully updated to: " + status;
    }
}
