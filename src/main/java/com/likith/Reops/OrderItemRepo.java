package com.likith.Reops;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import com.likith.Entity.OrderItem;

@Service
public interface OrderItemRepo extends CrudRepository<OrderItem, Integer>{

}
