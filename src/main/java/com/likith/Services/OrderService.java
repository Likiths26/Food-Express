package com.likith.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.likith.Entity.Order;
import com.likith.Entity.OrderItem;
import com.likith.Reops.OrderItemRepo;
import com.likith.Reops.OrderRepo;

@Service
public class OrderService {
	
	@Autowired
	OrderRepo order;
	
	@Autowired
	OrderItemRepo orderItem;

	public Order saveToOrder(Order order2) {
		Order save = order.save(order2);
		return save;
	}

	public void saveToItems(OrderItem orderItem2) {
		OrderItem save = orderItem.save(orderItem2);
		
	}
	
	
}
