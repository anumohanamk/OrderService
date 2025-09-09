package com.retail.order.client;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.retail.order.pojo.Item;
import com.retail.order.pojo.OrderStatus;
import com.retail.order.pojo.Orders;
import com.retail.order.pojo.Users;
import com.retail.order.repo.OrderServiceRepo;

@Service
public class OrderClient {

	@Autowired
	OrderServiceRepo orderRepo;
	
	@Autowired
	UserClient userClient;
	
	/**
	 * creates a new order for a user
	 * also fetches user details from user service before saving
	 * @param orders, the order details to be created
	 * @return OK status if order created successfully else returns 400,Bad request
	 */
	public ResponseEntity<?> createOrders(Orders orders){
		
		orders.setOrderId(UUID.randomUUID().toString());
		orders.setOrderStatus(OrderStatus.PENDING);
		List<Item> item = orders.getItems();
		item.forEach(items->{items.setTotalPrice(Double.valueOf(items.getPrice() * items.getQuantity()));});
		orders.setTotalPrice(item.stream().mapToDouble(i->Double.valueOf(i.getTotalPrice())).sum());
		orders.setOrderCreatedAt(new Date());
		ResponseEntity<Users> user = userClient.getUserDetails(orders.getUserEmail());
		if(user.getStatusCode() == HttpStatus.OK) {
			orders.setShippingAddress(user.getBody());
		}else {
			return new ResponseEntity<>("User Not Found. Cancelling order.",HttpStatus.BAD_REQUEST);
		}
		orders = orderRepo.save(orders);

		/**
		 * 		update status PENDING->CONFIRMED->SHIPPED->DELIVERED

		 */
		return new ResponseEntity<>(orders,HttpStatus.OK);
		
	}
	
	/**
	 * Retrieves all order details of user
	 * @param userEmail, email id of user
	 * @return list of orders
	 */
	public ResponseEntity<?> getOrderDetails(String userEmail){
		List<Orders> orders = orderRepo.findByUserEmail(userEmail);
		return new ResponseEntity<>(orders,HttpStatus.OK);
		
	}
}
