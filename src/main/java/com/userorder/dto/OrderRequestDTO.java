package com.userorder.dto;

public class OrderRequestDTO {
    private String product;
    private Double amount;
    private Long userId;
    private int status;

    public OrderRequestDTO(String product, Double amount, Long userId, int status) {
        this.product = product;
        this.amount = amount;
        this.userId = userId;
        this.status = status;
    }

    public String getProduct() {
        return product;
    }

    public Double getAmount() {
        return amount;
    }

    public Long getUserId() {
        return userId;
    }

    public int getStatus() {
        return status;
    }
}
