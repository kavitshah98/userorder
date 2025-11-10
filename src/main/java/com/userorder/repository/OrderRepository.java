package com.userorder.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.userorder.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
     List<Order> findByUserId(Long userId);

     List<Order> findByAmountGreaterThan(Double amount);

     @Query("select o from Order o where o.user.id = :userId and o.amount>:minAmount")
     List<Order> findHighValueOrdersForUser(@Param("userId") Long userId, @Param("minAmount") Double amount);
}
