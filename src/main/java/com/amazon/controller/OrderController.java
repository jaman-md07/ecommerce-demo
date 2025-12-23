package com.amazon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.amazon.entity.OrderEntity;
import com.amazon.request.OrderRequest;
import com.amazon.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
	
	@Autowired
	private OrderService orderService;
	
	@PutMapping("{orderId}/status")
	public ResponseEntity<OrderEntity> updateOrderStatus(@PathVariable long orderId,
			@RequestParam String status){
		
		OrderEntity updatedOrder = orderService.updateOrderStatus(orderId, status);
		
		return ResponseEntity.ok(updatedOrder);
	}
//	public ResponseEntity<OrderEntity> createOrder(@RequestBody OrderRequest req){
//		return ResponseEntity.ok(null).createOrder(req);
//	}

}
