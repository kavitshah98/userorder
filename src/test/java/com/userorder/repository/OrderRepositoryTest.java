package com.userorder.repository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.userorder.enums.OrderStatus;
import com.userorder.model.Order;
import com.userorder.model.User;

@DataJpaTest
public class OrderRepositoryTest {
    
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void shouldSaveOrder() {
        User user = new User("Testing", "testing@testing.com");
        userRepository.save(user);

        Order order = new Order("test", 10.0, user, OrderStatus.SHIPPED);

        orderRepository.save(order);

        List<Order> orders = orderRepository.findAll();

        assertEquals(1, orders.size());
        assertTrue(orders.get(0).getProduct().equals("test"));
        assertTrue(orders.get(0).getAmount()==10.0);
        assertTrue(orders.get(0).getOrderStatus()==OrderStatus.SHIPPED);
    }
}
