package com.codomax.ecommerce.service;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.codomax.ecommerce.dto.*;
import com.codomax.ecommerce.entity.*;
import com.codomax.ecommerce.exception.ResourceNotFoundException;
import com.codomax.ecommerce.repository.*;

@Service
public class OrderService {
    private final CustomerRepository customers;
    private final ProductRepository products;
    private final CustomerOrderRepository orders;

    public OrderService(CustomerRepository customers, ProductRepository products,
                        CustomerOrderRepository orders) {
        this.customers = customers; this.products = products; this.orders = orders;
    }

    @Transactional
    public CustomerOrder placeOrder(PlaceOrderRequest request) {
        Customer customer = customers.findById(request.getCustomerId())
            .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest item : request.getItems()) {
            Product product = products.findById(item.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + item.getProductId()));
            if (product.getStockQuantity() < item.getQuantity())
                throw new IllegalArgumentException("Insufficient stock for product: " + product.getName());
            product.setStockQuantity(product.getStockQuantity() - item.getQuantity());
            products.save(product);
            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
        }
        return orders.save(new CustomerOrder(customer, total));
    }

    public List<CustomerOrder> getAll() { return orders.findAll(); }
    public CustomerOrder getById(Long id) {
        return orders.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id));
    }
    public List<CustomerOrder> getByCustomer(Long customerId) {
        if (!customers.existsById(customerId))
            throw new ResourceNotFoundException("Customer not found: " + customerId);
        return orders.findByCustomerIdOrderByCreatedAtDesc(customerId);
    }
}
