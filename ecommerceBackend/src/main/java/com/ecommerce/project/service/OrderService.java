package com.ecommerce.project.service;

import java.util.List;

import com.ecommerce.project.entities.Customer;
import com.ecommerce.project.entities.Orders;

public interface OrderService {

	Orders saveOrder(Orders order);
	List<Orders> getAllOrders();
	List<Orders> getCustomerOrders(Customer customer);
	Orders findById(int id);
	public List<Orders> findByCustomerId(int custid);
}


