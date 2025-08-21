// package com.ausyexpo.controller;

// import com.ausyexpo.model.Order;
// import com.ausyexpo.service.OrderService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.access.prepost.PreAuthorize;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;
// import java.util.Optional;

// @RestController
// @RequestMapping("/api/orders")
// @CrossOrigin(origins = "http://localhost:3000") // React URL
// public class OrderController {

// @Autowired
// private OrderService orderService;

// // Get all orders
// @GetMapping
// @PreAuthorize("hasRole('ADMIN') or hasRole('HR')")
// public ResponseEntity<List<Order>> getAllOrders() {
// try {
// List<Order> orders = orderService.getAllOrders();
// return ResponseEntity.ok(orders);
// } catch (Exception e) {
// return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
// }
// }

// // Get order by ID
// @GetMapping("/{id}")
// @PreAuthorize("hasRole('ADMIN') or hasRole('HR')")
// public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
// try {
// Optional<Order> order = orderService.getOrderById(id);
// return order.map(ResponseEntity::ok).orElseGet(() ->
// ResponseEntity.notFound().build());
// } catch (Exception e) {
// return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
// }
// }

// // Create new order
// @PostMapping
// @PreAuthorize("hasRole('ADMIN')")
// public ResponseEntity<?> createOrder(@RequestBody Order order) {
// try {
// Order createdOrder = orderService.createOrder(order);
// return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
// } catch (RuntimeException e) {
// return ResponseEntity.badRequest().body(e.getMessage());
// } catch (Exception e) {
// return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
// .body("An error occurred while creating the order");
// }
// }

// // Update order
// @PutMapping("/{id}")
// @PreAuthorize("hasRole('ADMIN')")
// public ResponseEntity<?> updateOrder(@PathVariable Long id, @RequestBody
// Order orderDetails) {
// try {
// Order updatedOrder = orderService.updateOrder(id, orderDetails);
// return ResponseEntity.ok(updatedOrder);
// } catch (RuntimeException e) {
// return ResponseEntity.badRequest().body(e.getMessage());
// } catch (Exception e) {
// return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
// .body("An error occurred while updating the order");
// }
// }

// // Delete order
// @DeleteMapping("/{id}")
// @PreAuthorize("hasRole('ADMIN')")
// public ResponseEntity<?> deleteOrder(@PathVariable Long id) {
// try {
// orderService.deleteOrder(id);
// return ResponseEntity.ok().body("Order deleted successfully");
// } catch (RuntimeException e) {
// return ResponseEntity.badRequest().body(e.getMessage());
// } catch (Exception e) {
// return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
// .body("An error occurred while deleting the order");
// }
// }
// }
