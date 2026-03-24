package com.example.OrderService.Controller;

import com.example.OrderService.DTO.OrderResponseDto;
import com.example.OrderService.DTO.ProductDto;
import com.example.OrderService.DTO.UserDto;
import com.example.OrderService.Model.Order;
import com.example.OrderService.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    @PostMapping
    public Order addorder(@RequestBody Order order){
        return service.addOrder(order);
    }

    @GetMapping
    public List<Order> getallorders(){
        return service.getAllOrders();
    }


    @GetMapping("/details/{id}")
    public OrderResponseDto getOrderDetails(@PathVariable int id){
        return service.getCompleteOrder(id);
    }
    }



