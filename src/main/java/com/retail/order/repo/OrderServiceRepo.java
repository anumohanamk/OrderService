package com.retail.order.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.retail.order.pojo.Orders;

@Repository
public interface OrderServiceRepo extends MongoRepository<Orders, String>{
	
    List<Orders> findByUserEmail(String userEmail);


}
