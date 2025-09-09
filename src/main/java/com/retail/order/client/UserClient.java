package com.retail.order.client;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.retail.order.pojo.Users;


@FeignClient(name="USERSERVICE",fallback=UserServiceFallBack.class)
public interface UserClient {
	
	/**
	 * Retrieves user details before creating an order
	 * @param userEmail, email id of user who placed the order
	 * @return the user's details
	 */
	@GetMapping("/user/{userEmail}/details")
	ResponseEntity<Users> getUserDetails(@PathVariable String userEmail);

}
