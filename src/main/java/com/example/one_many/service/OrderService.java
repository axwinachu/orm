package com.example.one_many.service;

import com.example.one_many.model.Orders;
import com.example.one_many.model.Users;
import com.example.one_many.repository.Ordersrepository;
import com.example.one_many.repository.UserRepository;
import org.hibernate.query.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    Ordersrepository repo;
    @Autowired
    UserRepository users;
    public void placeOrders(int id,Orders orders) {
      Users user= users.findById(id).orElseThrow(()->new RuntimeException("user Not found"));
      orders.setUser(user);
      repo.save(orders);
    }
}
