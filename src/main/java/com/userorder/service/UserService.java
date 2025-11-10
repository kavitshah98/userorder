package com.userorder.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.userorder.dto.OrderResponseDTO;
import com.userorder.dto.UserResponseDTO;
import com.userorder.model.User;
import com.userorder.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream().map(this::mapToUserResponseDTO).collect(Collectors.toList());
    }

    public UserResponseDTO addUser(User user) {
        User savedUser = userRepository.save(user);
        return mapToUserResponseDTO(savedUser);

    }

    private UserResponseDTO mapToUserResponseDTO(User user) {
        List<OrderResponseDTO> orders = user.getOrders() == null ? List.of() :
            user.getOrders().stream().map(order->new OrderResponseDTO(order.getId(), order.getProduct(), order.getAmount(), order.getOrderStatus().getStatus())).collect(Collectors.toList());

        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), orders);
    }

}
