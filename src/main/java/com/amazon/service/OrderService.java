package com.amazon.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amazon.entity.OrderEntity;
import com.amazon.exception.OrderNotFoundException;
import com.amazon.repository.OrderRepository;
import com.amazon.request.OrderRequest;

@Service
public class OrderService {

	@Autowired
	private OrderRepository orderRepository;
 
	public OrderEntity updateOrderStatus(long orderId, String status) {

		OrderEntity order = orderRepository.findById(orderId)
				.orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + orderId));
		order.setStatus(status); 
		return orderRepository.save(order);
	}
	
//	public OrderEntity createOrder(OrderRequest req) {
//		OrderEntity order = new OrderEntity();
//		order.setProdName(req.getProdName());
//		order.setOrderDate(req.getOrderDate());
//		order.setAmount(req.getAmount());
//		order.setShipAddress(req.getShipAddress());
//		order.setStatus(req.getStatus());
//		return orderRepository.save(order);
//	}

}
