package com.ecommerce.project.service;

import java.util.List;
import java.util.Optional;

import com.ecommerce.project.entities.OrderDetails;
import com.ecommerce.project.entities.Orders;


public interface OrderDetailsService {

	void saveOrderDetails(OrderDetails od);
	OrderDetails findById(int id);
	List<OrderDetails> findByOrder(Orders order);
	
}
