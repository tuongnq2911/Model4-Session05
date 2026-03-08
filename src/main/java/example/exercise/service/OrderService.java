package example.exercise.service;

import example.exercise.model.dto.OrderSummary;
import example.exercise.model.dto.PaginationResponse;
import example.exercise.model.entity.Order;
import example.exercise.repository.OrderRepository;
import org.aspectj.weaver.ast.Or;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    // Bài 1
    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    public List<Order> getOrdersByCustomerName(String name) {
        return orderRepository.findByCustomerNameContaining(name);
    }

    // Bài 2
    public List<Order> getAllOrdersSorted(String field, String direction) {
        Sort sort = direction.equalsIgnoreCase("asc") ? Sort.by(field).ascending() : Sort.by(field).descending();
        return orderRepository.findAll(sort);
    }
    // Bài 3
    public Page<Order> getOrdersPaged(int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("createdAt").descending());
        // page - 1 nhằm đảm bảo trải nghiệm cho khách hàng
        return orderRepository.findAll(pageable);
    }

    // Bài 4
    public List<Order> findOrderHighPrice(){
        return orderRepository.findOrderHighPrice();
    }

    // Bài 5
    public PaginationResponse<OrderSummary> findAllAndPagination(Pageable pageable){
        Page<OrderSummary> page = orderRepository.findAllAndPagination(pageable);
        PaginationResponse paginationResponse = new PaginationResponse(page);
        return paginationResponse;
    }

    // Bài 6
    public PaginationResponse filterOrders(String status, Double minPrice, Pageable pageable) {
        // Gọi Repository xử lý lọc, phân trang và projection
        Page<OrderSummary> page = orderRepository.filterOrders(status, minPrice, pageable);

        // Chuyển đổi Page thành PaginationPesponse
        PaginationResponse paginationResponse = new PaginationResponse();
        paginationResponse.setData(page.getContent());
        paginationResponse.setTotalPage(page.getTotalPages());
        paginationResponse.setTotalElement(page.getTotalElements());
        paginationResponse.setCurrentPage(page.getNumber() + 1);

        return paginationResponse;
    }
}
