package com.example.OrderService.Service;

import com.example.OrderService.DTO.OrderResponseDto;
import com.example.OrderService.DTO.ProductDto;
import com.example.OrderService.DTO.UserDto;
import com.example.OrderService.Model.Order;
import com.example.OrderService.Repository.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepo repo;
    @Autowired
    private WebClient webClient;

    public Order addOrder(Order order){
        return repo.save(order);
    }

    public List<Order> getAllOrders(){
        return repo.findAll();
    }

    public OrderResponseDto getCompleteOrder(int id){

        Order order = repo.findById(id).orElse(null);

        if(order == null){
            return null;
        }

        UserDto user = webClient.get()
                .uri("http://localhost:8081/users/" + order.getUserid())
                .retrieve()
                .bodyToMono(UserDto.class)
                .block();

        ProductDto product = webClient.get()
                .uri("http://localhost:8080/Products/" + order.getProductid())
                .retrieve()
                .bodyToMono(ProductDto.class)
                .block();

        OrderResponseDto response = new OrderResponseDto();
        response.setOrder(order);
        response.setUser(user);
        response.setProduct(product);

        return response;
    }
}
