package com.codomax.ecommerce.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.codomax.ecommerce.dto.PlaceOrderRequest;
import com.codomax.ecommerce.entity.CustomerOrder;
import com.codomax.ecommerce.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service) { this.service = service; }

    @GetMapping public List<CustomerOrder> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public CustomerOrder getById(@PathVariable Long id) { return service.getById(id); }
    @GetMapping("/customer/{customerId}")
    public List<CustomerOrder> getByCustomer(@PathVariable Long customerId) {
        return service.getByCustomer(customerId);
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public CustomerOrder placeOrder(@Valid @RequestBody PlaceOrderRequest request) {
        return service.placeOrder(request);
    }
}
