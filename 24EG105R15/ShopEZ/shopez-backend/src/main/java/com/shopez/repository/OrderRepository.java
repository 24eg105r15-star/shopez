package com.shopez.repository;

import com.shopez.model.Order;
import com.shopez.model.Order.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findByOrderNumber(String orderNumber);
    Page<Order> findByUser_Id(Long userId, Pageable pageable);
    List<Order> findByStatus(OrderStatus status);
    Page<Order> findByStatusAndUser_Id(OrderStatus status, Long userId, Pageable pageable);
}
