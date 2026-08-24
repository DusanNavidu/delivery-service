package com.ecamarketplace.delivery_service.repository;

import com.ecamarketplace.delivery_service.entity.DeliveryOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * @author Dusan
 * @date 8/24/2026
 */

@Repository
public interface DeliveryOrderRepository extends JpaRepository<DeliveryOrder, Long> {
    Optional<DeliveryOrder> findByTrackingNumber(String trackingNumber);
    List<DeliveryOrder> findByCustomerEmailOrderByIdDesc(String customerEmail);
}
