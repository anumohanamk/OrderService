package com.retail.order.client;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.retail.order.pojo.Users;

@Component
public class UserServiceFallBack implements UserClient{

	@Override
	public ResponseEntity<Users> getUserDetails(String userEmail) {
		return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

	}

}
