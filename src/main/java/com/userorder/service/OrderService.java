package com.userorder.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.userorder.dto.OrderResponseDTO;
import com.userorder.enums.OrderStatus;
import com.userorder.model.Order;
import com.userorder.repository.OrderRepository;
import com.userorder.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.userorder.dto.OrderRequestDTO;
import com.userorder.model.User;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    public List<OrderResponseDTO> getAllOrders() {
        return this.orderRepository.findAll().stream().map(this::mapOrderResponseDTO).collect(Collectors.toList());
    }

    public Page<OrderResponseDTO> getAllOrdersPaged(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        Page<Order> orders = orderRepository.findAll(pageable);
        return orders.map(this::mapOrderResponseDTO);
    }

    public OrderResponseDTO addOrder(OrderRequestDTO orderRequestDTO) {
        User user = userRepository.findById(orderRequestDTO.getUserId()).orElseThrow(() -> new IllegalArgumentException("User not found!!"));

        Order order = new Order();
        order.setAmount(orderRequestDTO.getAmount());
        order.setProduct(orderRequestDTO.getProduct());
        order.setUser(user);

        Order savedOrder = orderRepository.save(order);
        return mapOrderResponseDTO(savedOrder);
    }

    public List<OrderResponseDTO> getOrdersForUserid(Long id) {
        return orderRepository.findByUserId(id).stream().map(this::mapOrderResponseDTO).collect(Collectors.toList());
    }

    public List<OrderResponseDTO> getOrdersWhereAmountGreaterThan(Double amount) {
        return orderRepository.findByAmountGreaterThan(amount).stream().map(this::mapOrderResponseDTO).collect(Collectors.toList());
    }

    public List<OrderResponseDTO> getHighValuedOrdersForUser(Long userId, Double amount) {
        return orderRepository.findHighValueOrdersForUser(userId, amount).stream().map(this::mapOrderResponseDTO).collect(Collectors.toList());
    }

    public OrderResponseDTO updateOrderStatus(Long id, int status) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("No order found"));
        order.setOrderStatus(OrderStatus.values()[status]);
        Order savedOrder = orderRepository.save(order);

        return mapOrderResponseDTO(savedOrder);
    }

    public OrderResponseDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("No order found"));
        return mapOrderResponseDTO(order);
    }

    private OrderResponseDTO mapOrderResponseDTO(Order order) {
        return new OrderResponseDTO(order.getId(), order.getProduct(), order.getAmount(), order.getOrderStatus().getStatus());
    }
}
