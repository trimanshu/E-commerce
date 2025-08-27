package com.ezybuy.project.service;

import java.util.List;
import java.util.Optional;

import com.ezybuy.project.entities.OrderDetails;
import com.ezybuy.project.entities.Orders;


public interface OrderDetailsService {

	void saveOrderDetails(OrderDetails od);
	OrderDetails findById(int id);
	List<OrderDetails> findByOrder(Orders order);
	
}
