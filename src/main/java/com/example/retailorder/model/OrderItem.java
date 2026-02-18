package com.example.retailorder.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Column;
import jakarta.persistence.Table;


import com.fasterxml.jackson.annotation.JsonBackReference;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
public class OrderItem {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 @ManyToOne(fetch = FetchType.LAZY)
 @JoinColumn(name = "order_id", nullable = false)
 @JsonBackReference
 private Order order;
 @ManyToOne(fetch = FetchType.EAGER)
 @JoinColumn(name = "product_id", nullable = false)
 private Product product;
 @Column(nullable = false)
 private int quantity;
 @Column(name = "unit_price", nullable = false)
 private BigDecimal unitPrice;
 @Column(name = "line_total", nullable = false)
 private BigDecimal lineTotal;
 // Default constructor
 public OrderItem() {}
 // All getters and setters manually ...
 public Long getId() { return id; }
 public void setId(Long id) { this.id = id; }
 public Order getOrder() { return order; }
 public void setOrder(Order o) { this.order = o; }
 public Product getProduct() { return product; }
 public void setProduct(Product p) { this.product = p; }
 public int getQuantity() { return quantity; }
 public void setQuantity(int q) { this.quantity = q; }
 public BigDecimal getUnitPrice() { return unitPrice; }
 public void setUnitPrice(BigDecimal p) { this.unitPrice = p; }
 public BigDecimal getLineTotal() { return lineTotal; }
 public void setLineTotal(BigDecimal t) { this.lineTotal = t; }
}