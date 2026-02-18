package com.example.retailorder.model;

import jakarta.persistence.*;


import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "orders")
public class Order {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 @Column(name = "order_number", nullable = false, unique = true)
 private String orderNumber;
 @ManyToOne(fetch = FetchType.EAGER)
 @JoinColumn(name = "customer_id", nullable = false)
 private Customer customer;
 @Column(name = "order_date")
 private LocalDateTime orderDate;
 @Column(length = 20)
 private String status = "PENDING";
 @Column(name = "total_amount")
 private BigDecimal totalAmount = BigDecimal.ZERO;
 @Column(name = "shipping_address", length = 500)
 private String shippingAddress;
 @Column(name = "payment_mode", length = 30)
 private String paymentMode;
 private String remarks;
 @OneToMany(mappedBy = "order", cascade = CascadeType.ALL,
 orphanRemoval = true, fetch = FetchType.LAZY)
 @JsonManagedReference
 private List<OrderItem> orderItems = new ArrayList<>();
 // Default constructor
 public Order() {}
 // All getters and setters (write manually, no Lombok)
 public Long getId() { return id; }
 public void setId(Long id) { this.id = id; }
 public String getOrderNumber() { return orderNumber; }
 public void setOrderNumber(String n) { this.orderNumber = n; }
 // ... write all remaining getters and setters ...
 // Helper method to add order items
 public void addOrderItem(OrderItem item) {
 orderItems.add(item);
 item.setOrder(this);
 }
 @PrePersist
 protected void onCreate() {
 this.orderDate = LocalDateTime.now();
 }
 public BigDecimal getTotalAmount() {
	    return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
	    this.totalAmount = totalAmount;
	}
	public List<OrderItem> getOrderItems() {
	    return orderItems;
	}

	public void setOrderItems(List<OrderItem> orderItems) {
	    this.orderItems = orderItems;
	}


}