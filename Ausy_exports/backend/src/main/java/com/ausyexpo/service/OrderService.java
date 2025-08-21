// package com.ausyexpo.service;

// import com.ausyexpo.model.Order;
// import com.ausyexpo.repository.OrderRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Sort;
// import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional;

// import java.time.LocalDate;
// import java.util.List;
// import java.util.Optional;

// @Service
// @Transactional
// public class OrderService {

// @Autowired
// private OrderRepository orderRepository;

// // Get all orders sorted by orderDate (latest first)
// public List<Order> getAllOrders() {
// return orderRepository.findAll(Sort.by(Sort.Direction.DESC, "orderDate"));
// }

// // Get order by ID
// public Optional<Order> getOrderById(Long id) {
// return orderRepository.findById(id);
// }

// // Create new order with basic validations
// public Order createOrder(Order order) {
// if (order.getCustomerName() == null ||
// order.getCustomerName().trim().isEmpty()) {
// throw new RuntimeException("Customer name is required");
// }
// if (order.getMaterial() == null || order.getMaterial().trim().isEmpty()) {
// throw new RuntimeException("Material is required");
// }
// if (order.getQuantity() == null || order.getQuantity() <= 0) {
// throw new RuntimeException("Quantity must be greater than zero");
// }
// if (order.getOrderDate() == null) {
// order.setOrderDate(LocalDate.now());
// }
// if (order.getRequiredDate() == null) {
// throw new RuntimeException("Required date is mandatory");
// }
// return orderRepository.save(order);
// }

// // Update an existing order
// public Order updateOrder(Long id, Order updatedOrder) {
// Optional<Order> optionalOrder = orderRepository.findById(id);
// if (!optionalOrder.isPresent()) {
// throw new RuntimeException("Order not found with id: " + id);
// }

// Order existingOrder = optionalOrder.get();
// existingOrder.setCustomerName(updatedOrder.getCustomerName());
// existingOrder.setMaterial(updatedOrder.getMaterial());
// existingOrder.setQuantity(updatedOrder.getQuantity());
// existingOrder.setOrderDate(updatedOrder.getOrderDate());
// existingOrder.setRequiredDate(updatedOrder.getRequiredDate());

// return orderRepository.save(existingOrder);
// }

// // Delete an order
// public void deleteOrder(Long id) {
// Optional<Order> optionalOrder = orderRepository.findById(id);
// if (!optionalOrder.isPresent()) {
// throw new RuntimeException("Order not found with id: " + id);
// }
// orderRepository.deleteById(id);
// }

// // Search orders by customer name or material
// public List<Order> searchOrders(String searchTerm) {
// if (searchTerm == null || searchTerm.trim().isEmpty()) {
// return getAllOrders();
// }
// return orderRepository.searchOrders(searchTerm.trim());
// }

// // Search orders within a date range
// public List<Order> searchOrdersByDateRange(LocalDate startDate, LocalDate
// endDate, String searchTerm) {
// if (searchTerm == null || searchTerm.trim().isEmpty()) {
// return orderRepository.findByOrderDateBetween(startDate, endDate);
// }
// return orderRepository.searchOrdersByDateAndTerm(startDate, endDate,
// searchTerm.trim());
// }
// }
