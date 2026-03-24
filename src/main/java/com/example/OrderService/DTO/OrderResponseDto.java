package com.example.OrderService.DTO;

import com.example.OrderService.Model.Order;

public class OrderResponseDto {

    private Order order;
    private UserDto user;
    private ProductDto product;

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }

    public ProductDto getProduct() {
        return product;
    }

    public void setProduct(ProductDto product) {
        this.product = product;
    }
}
