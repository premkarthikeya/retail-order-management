package com.example.retailorder.service;


import com.example.retailorder.model.Order;
import com.example.retailorder.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ReportService {

    private final OrderRepository repository;

    public ReportService(OrderRepository repository) {
        this.repository = repository;
    }

    public BigDecimal totalSales() {
        return repository.findAll()
                .stream()
                .map(Order::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }
}

