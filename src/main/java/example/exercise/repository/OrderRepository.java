package example.exercise.repository;

import example.exercise.model.dto.OrderSummary;
import example.exercise.model.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByStatus(String status);
    List<Order> findByCustomerNameContaining(String name);

    // Bài 4
    @Query("SELECT o FROM Order o WHERE o.totalPrice > " +
            "(SELECT AVG(o2.totalPrice) FROM Order o2 WHERE MONTH(o2.createdAt) = MONTH(CURRENT_DATE ))")
    List<Order> findOrderHighPrice();

    // Bài 5
    @Query("SELECT NEW example.exercise.model.dto.OrderSummary(o.orderCode,o.customerName,o.totalPrice) FROM Order o")
    Page<OrderSummary> findAllAndPagination(Pageable pageable);

    // Bài 6
    @Query("SELECT NEW example.exercise.model.dto.OrderSummary(o.orderCode, o.customerName, o.totalPrice) " +
    "FROM Order o " +
    "WHERE (:status IS NULL OR o.status = :status) " +
    "AND (:minPrice IS NULL OR o.totalPrice >= :minPrice)")
    Page<OrderSummary> filterOrders(@Param("status") String status, @Param("minPrice") Double minPrice, Pageable pageable);
}
