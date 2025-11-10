package com.userorder.controller;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.userorder.dto.OrderRequestDTO;
import com.userorder.dto.OrderResponseDTO;
import com.userorder.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<OrderResponseDTO> getOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public OrderResponseDTO getOrderById(@PathVariable("id") Long id) {
        return orderService.getOrderById(id);
    }

    @GetMapping("/paged")
    public Page<OrderResponseDTO> getOrdersPaged(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue= "5") int size,
        @RequestParam(defaultValue = "id") String sortBy
        ) {
            return orderService.getAllOrdersPaged(page, size, sortBy);
        }

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderRequestDTO order) {
        try {
            OrderResponseDTO response = orderService.addOrder(order);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PatchMapping("/{id}/status")
    public OrderResponseDTO updateOrderStatus(@PathVariable("id") Long id, @RequestBody OrderRequestDTO dto) {
        return orderService.updateOrderStatus(id,dto.getStatus());
    }

    @GetMapping("/user/{userId}")
    public List<OrderResponseDTO> getOrdersForUser(@PathVariable("userId") Long id) {
        return orderService.getOrdersForUserid(id);
    }

    @GetMapping("/amount/{minAmount}")
    public List<OrderResponseDTO> getOrdersAboveAmount(@PathVariable Double minAmount) {
        return orderService.getOrdersWhereAmountGreaterThan(minAmount);
    }
}
