package com.example.one_many.repository;

import com.example.one_many.model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Ordersrepository extends JpaRepository<Orders,Integer> {
}
