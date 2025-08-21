// package com.ausyexpo.repository;

// import com.ausyexpo.model.Order;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.data.repository.query.Param;
// import org.springframework.stereotype.Repository;

// import java.time.LocalDate;
// import java.util.List;

// @Repository
// public interface OrderRepository extends JpaRepository<Order, Long> {

// // Find orders by customer name (partial match)
// List<Order> findByCustomerNameContainingIgnoreCase(String customerName);

// // Find orders by material (partial match)
// List<Order> findByMaterialContainingIgnoreCase(String material);

// // Find orders by exact order date
// List<Order> findByOrderDate(LocalDate orderDate);

// // Find orders between two dates
// List<Order> findByOrderDateBetween(LocalDate startDate, LocalDate endDate);

// // Search orders by multiple fields
// @Query("SELECT o FROM Order o WHERE " +
// "LOWER(o.customerName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
// "LOWER(o.material) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
// List<Order> searchOrders(@Param("searchTerm") String searchTerm);

// // Search orders within a date range and by search term
// @Query("SELECT o FROM Order o WHERE " +
// "(o.orderDate BETWEEN :startDate AND :endDate) AND " +
// "(LOWER(o.customerName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
// "LOWER(o.material) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
// List<Order> searchOrdersByDateAndTerm(@Param("startDate") LocalDate
// startDate,
// @Param("endDate") LocalDate endDate,
// @Param("searchTerm") String searchTerm);
// }
