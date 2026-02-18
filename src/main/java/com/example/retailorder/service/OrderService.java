package com.example.retailorder.service;


import com.example.retailorder.model.Order;
import com.example.retailorder.model.OrderItem;
import com.example.retailorder.model.Product;
import com.example.retailorder.repository.OrderRepository;
import com.example.retailorder.repository.ProductRepository;
import com.example.retailorder.exception.InsufficientStockException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;

    public OrderService(OrderRepository orderRepo, ProductRepository productRepo) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
    }

    @Transactional
    public Order placeOrder(Order order) {

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem item : order.getOrderItems()) {

            Product product = productRepo.findById(item.getProduct().getId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            // CHECK STOCK
            if (product.getStockQuantity() < item.getQuantity()) {
                throw new InsufficientStockException(
                        "Not enough stock for product: " + product.getName());
            }

            // REDUCE STOCK
            product.setStockQuantity(product.getStockQuantity() - item.getQuantity());

            // CALCULATE PRICE
            BigDecimal unitPrice = product.getPrice();

            BigDecimal lineTotal = unitPrice.multiply(BigDecimal.valueOf(item.getQuantity()));

            // SET VALUES
            item.setOrder(order);
            item.setUnitPrice(unitPrice);
            item.setLineTotal(lineTotal);

            total = total.add(lineTotal);
        }

        order.setTotalAmount(total);

        return orderRepo.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    public Order getById(Long id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}
