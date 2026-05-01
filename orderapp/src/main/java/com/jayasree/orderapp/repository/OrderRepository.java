package com.jayasree.orderapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jayasree.orderapp.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {

}
