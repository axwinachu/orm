package com.example.one_many.controller;

import com.example.one_many.model.Orders;
import com.example.one_many.service.OrderService;
import org.hibernate.query.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    OrderService orderService;
    @GetMapping("/")
    public String home(){
        return "orders Entry";
    }
    @PostMapping("/{id}")
    public void placeOrder(@PathVariable int id,@RequestBody Orders order){
        orderService.placeOrders(id,order);
    }
}
