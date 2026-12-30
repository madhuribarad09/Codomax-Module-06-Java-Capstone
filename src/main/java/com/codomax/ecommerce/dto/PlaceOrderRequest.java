package com.codomax.ecommerce.dto;

import java.util.List;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class PlaceOrderRequest {
    @NotNull private Long customerId;
    @NotEmpty @Valid private List<OrderItemRequest> items;
    public Long getCustomerId() { return customerId; }
    public List<OrderItemRequest> getItems() { return items; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public void setItems(List<OrderItemRequest> items) { this.items = items; }
}
