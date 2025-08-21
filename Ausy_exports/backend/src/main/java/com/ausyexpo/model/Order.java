// package com.ausyexpo.model;

// import jakarta.persistence.*;
// import jakarta.validation.constraints.NotBlank;
// import jakarta.validation.constraints.NotNull;
// import jakarta.validation.constraints.Size;

// import java.time.LocalDate;
// import java.time.LocalDateTime;

// @Entity
// @Table(name = "orders")
// public class Order {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @NotBlank
//     @Size(max = 100)
//     @Column(nullable = false)
//     private String customerName; // customer or company name

//     @NotBlank
//     @Size(max = 100)
//     @Column(nullable = false)
//     private String material;

//     @NotNull
//     @Column(nullable = false)
//     private Integer quantity;

//     @NotNull
//     @Column(nullable = false)
//     private LocalDate orderDate;

//     @NotNull
//     @Column(nullable = false)
//     private LocalDate requiredDate;

//     @Column(name = "created_at", nullable = false)
//     private LocalDateTime createdAt;

//     @Column(name = "updated_at")
//     private LocalDateTime updatedAt;

//     // Constructors
//     public Order() {
//         this.createdAt = LocalDateTime.now();
//         this.updatedAt = LocalDateTime.now();
//     }

//     public Order(String customerName, String material, Integer quantity, LocalDate orderDate, LocalDate requiredDate) {
//         this();
//         this.customerName = customerName;
//         this.material = material;
//         this.quantity = quantity;
//         this.orderDate = orderDate;
//         this.requiredDate = requiredDate;
//     }

//     // Getters and Setters
//     public Long getId() {
//         return id;
//     }

//     public void setId(Long id) {
//         this.id = id;
//     }

//     public String getCustomerName() {
//         return customerName;
//     }

//     public void setCustomerName(String customerName) {
//         this.customerName = customerName;
//     }

//     public String getMaterial() {
//         return material;
//     }

//     public void setMaterial(String material) {
//         this.material = material;
//     }

//     public Integer getQuantity() {
//         return quantity;
//     }

//     public void setQuantity(Integer quantity) {
//         this.quantity = quantity;
//     }

//     public LocalDate getOrderDate() {
//         return orderDate;
//     }

//     public void setOrderDate(LocalDate orderDate) {
//         this.orderDate = orderDate;
//     }

//     public LocalDate getRequiredDate() {
//         return requiredDate;
//     }

//     public void setRequiredDate(LocalDate requiredDate) {
//         this.requiredDate = requiredDate;
//     }

//     public LocalDateTime getCreatedAt() {
//         return createdAt;
//     }

//     public void setCreatedAt(LocalDateTime createdAt) {
//         this.createdAt = createdAt;
//     }

//     public LocalDateTime getUpdatedAt() {
//         return updatedAt;
//     }

//     public void setUpdatedAt(LocalDateTime updatedAt) {
//         this.updatedAt = updatedAt;
//     }

//     // Lifecycle Callbacks
//     @PrePersist
//     public void onCreate() {
//         this.createdAt = LocalDateTime.now();
//         this.updatedAt = LocalDateTime.now();
//     }

//     @PreUpdate
//     public void onUpdate() {
//         this.updatedAt = LocalDateTime.now();
//     }
// }
