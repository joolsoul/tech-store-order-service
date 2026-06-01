package com.techstore.order.repository;

import com.techstore.order.entity.Order;
import com.techstore.order.entity.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    Page<Order> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);

    @Query("SELECT o FROM Order o LEFT JOIN FETCH o.items WHERE o.id = :id")
    Optional<Order> findByIdWithItems(@Param("id") Long id);

    List<Order> findByUserIdAndStatus(Long userId, OrderStatus status);

    @Query("""
            SELECT DISTINCT oi.productId FROM Order o
            JOIN o.items oi
            WHERE o.userId = :userId AND o.status != 'CANCELLED'
            """)
    List<Long> findPurchasedProductIds(@Param("userId") Long userId);
}