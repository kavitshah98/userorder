package com.userorder.dto;

import java.util.List;

public class UserResponseDTO {
    private Long id;
    private String name;
    private String email;
    private List<OrderResponseDTO> orders;

    public UserResponseDTO(Long id, String name, String email, List<OrderResponseDTO> orders) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.orders = orders;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<OrderResponseDTO> getOrders() {
        return orders;
    }
    
}
