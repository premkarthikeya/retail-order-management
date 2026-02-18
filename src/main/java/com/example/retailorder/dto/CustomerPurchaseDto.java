package com.example.retailorder.dto;

import java.math.BigDecimal;

public class CustomerPurchaseDto {

    private String customerName;
    private BigDecimal totalSpent;

    public CustomerPurchaseDto() {}

    public CustomerPurchaseDto(String customerName, BigDecimal totalSpent) {
        this.customerName = customerName;
        this.totalSpent = totalSpent;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public BigDecimal getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(BigDecimal totalSpent) {
        this.totalSpent = totalSpent;
    }
}

