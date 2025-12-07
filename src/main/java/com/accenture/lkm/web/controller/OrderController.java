package com.accenture.lkm.web.controller;



import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.lkm.beans.OrderBean;
import com.accenture.lkm.exceptions.BurgerNameNotFoundException;
import com.accenture.lkm.service.OrderService;

@RestController
public class OrderController {

	@Autowired
	OrderService os;
	
	@PostMapping(value = "/orders" , consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
	public ResponseEntity<String> placeOrder(@Valid @RequestBody OrderBean ob, Errors error){
		if(error.hasErrors()) {
			throw new BurgerNameNotFoundException("invalid order : " + error.getAllErrors().toString());
		}
		return new ResponseEntity<>(os.addOrder(ob),HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<OrderBean>> getOrders(){
		return new ResponseEntity<>(os.getAllOrders(),HttpStatus.OK);
	}
	
	@GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<OrderBean> getOrderById(@PathVariable int id){
		OrderBean bean = os.getById(id);
	    return new ResponseEntity<>(bean, HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteOrder(@PathVariable int id) {
	    return new ResponseEntity<>(os.deleteOrder(id), HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<OrderBean> updateOrder(@PathVariable int id, @RequestBody OrderBean ob) {
	    return new ResponseEntity<>(os.updateOrder(id, ob), HttpStatus.OK);
	}

	@ExceptionHandler(BurgerNameNotFoundException.class)
	public ResponseEntity<?> errorHandling(BurgerNameNotFoundException be){
		return new ResponseEntity<>(be.getMessage(),HttpStatus.NOT_ACCEPTABLE);
	}
}
