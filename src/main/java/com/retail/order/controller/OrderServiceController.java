package com.retail.order.controller;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.retail.order.client.OrderClient;
import com.retail.order.client.UserClient;
import com.retail.order.pojo.Orders;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/order")
public class OrderServiceController {
	
	@Autowired
	OrderClient orderClient;
	
	@Value("${order.user.url}")
	String userServiceURL;
	
	@Autowired
	UserClient userClient;
	
	
	/**
	 * Retrieve all order details of a specific user
	 * @param userEmail, email Id of user
	 * @return a list of order details
	 */
	@GetMapping("/{userEmail}/orderDetails")
	@Cacheable(value="userOrders",key = "#userEmail")
	public ResponseEntity<?> getOrderDetails(@PathVariable String userEmail  ) {
		System.out.println("Request reached order service for user: "+userEmail);
		return orderClient.getOrderDetails(userEmail);
	}
	
	
	/**
	 * Creates an order, for a user
	 * @param order, details of order to be created
	 * @return the created order details
	 */
	@PostMapping("/createOrder")
	public ResponseEntity<?> createorders(@RequestBody @Valid Orders order){	
		return orderClient.createOrders(order);
	}

}
