package com.userorder.dto;

public class OrderResponseDTO {
    private Long id;
    private String product;
    private Double amount;
    private String status;

    public OrderResponseDTO(Long id, String product, Double amount, String status) {
        this.id = id;
        this.product = product;
        this.amount = amount;
        this.status = status;

    }

    public Long getId() {
        return id;
    }

    public String getProduct() {
        return product;
    }

    public Double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }
}
