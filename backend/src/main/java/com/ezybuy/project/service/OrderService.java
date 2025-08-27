package com.ezybuy.project.service;

import java.util.List;

import com.ezybuy.project.entities.Customer;
import com.ezybuy.project.entities.Orders;

public interface OrderService {

	Orders saveOrder(Orders order);
	List<Orders> getAllOrders();
	List<Orders> getCustomerOrders(Customer customer);
	Orders findById(int id);
}


