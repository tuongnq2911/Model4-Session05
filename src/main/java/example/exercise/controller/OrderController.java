package example.exercise.controller;

import example.exercise.model.dto.OrderSummary;
import example.exercise.model.dto.PaginationResponse;
import example.exercise.model.entity.Order;
import example.exercise.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;
    // Bài 1
    @GetMapping("/searchStatus")
    public ResponseEntity<List<Order>> findByStatus(@RequestParam("status") String status) {
        return new ResponseEntity<>(orderService.getOrdersByStatus(status), HttpStatus.OK);
    }

    @GetMapping("/searchByCustomer")
    public ResponseEntity<List<Order>> findByCustomerName(@RequestParam("customerName") String customerName) {
        return new ResponseEntity<>(orderService.getOrdersByCustomerName(customerName), HttpStatus.OK);
    }
    // Bài 2
    @GetMapping("/sort")
    public ResponseEntity<List<Order>> sort(@RequestParam("sortBy") String sortBy, @RequestParam("direction") String direction) {
        return new ResponseEntity<>(orderService.getAllOrdersSorted(sortBy, direction), HttpStatus.OK);
    }
    // Bài 3
    @GetMapping("/paging")
    public ResponseEntity<Page<Order>> paging(@RequestParam("page") int page, @RequestParam("size") int size) {
        return new ResponseEntity<>(orderService.getOrdersPaged(page, size),HttpStatus.OK);
    }

    // Bài 4
    @GetMapping("/high-value")
    public ResponseEntity<List<Order>> findOrderHighPrice(){
        return new ResponseEntity<>(orderService.findOrderHighPrice(), HttpStatus.OK);
    }

    // Bài 5
    @GetMapping("/findAllAndSearch")
    public ResponseEntity<PaginationResponse<OrderSummary>> findAllAndSearch(@RequestParam("page") int page, @RequestParam("size") int size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        return new ResponseEntity<>(orderService.findAllAndPagination(pageable), HttpStatus.OK);
    }

    // Bài 6
    @GetMapping("/filter")
    public ResponseEntity<PaginationResponse> filterOrders(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ){
        // Xử lý sắp xếp
        Sort sort = direction.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();

        // Tạo pageable
        Pageable pageable = PageRequest.of(page - 1, size, sort);

        // Trả về kết quả
        return new ResponseEntity<>(orderService.filterOrders(status, minPrice, pageable), HttpStatus.OK);
    }
}
