package com.retail.order.pojo;

import java.util.Date;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(value = "Order")
public class  Orders{
	
	@Id
	String orderId;
	String userEmail;
	List<Item> items;
	Double totalPrice;
	Date orderCreatedAt;
	OrderStatus orderStatus;
	Payment paymentDeatils;
	Users shippingAddress;
	@LastModifiedDate
	Date orderUpdatedAt;
	
	
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	
	
	public List<Item> getItems() {
		return items;
	}
	public void setItems(List<Item> items) {
		this.items = items;
	}
	public Double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(Double totalPrice) {
		this.totalPrice = totalPrice;
	}
	public Date getOrderCreatedAt() {
		return orderCreatedAt;
	}
	public void setOrderCreatedAt(Date orderCreatedAt) {
		this.orderCreatedAt = orderCreatedAt;
	}
	public OrderStatus getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(OrderStatus orderStatus) {
		this.orderStatus = orderStatus;
	}
	public Payment getPaymentDeatils() {
		return paymentDeatils;
	}
	public void setPaymentDeatils(Payment paymentDeatils) {
		this.paymentDeatils = paymentDeatils;
	}
	public Users getShippingAddress() {
		return shippingAddress;
	}
	public void setShippingAddress(Users shippingAddress) {
		this.shippingAddress = shippingAddress;
	}
	public Date getOrderUpdatedAt() {
		return orderUpdatedAt;
	}
	public void setOrderUpdatedAt(Date orderUpdatedAt) {
		this.orderUpdatedAt = orderUpdatedAt;
	}

	
	
}
