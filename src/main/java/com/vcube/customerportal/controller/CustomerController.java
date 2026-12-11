package com.vcube.customerportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.customerportal.model.Customer;
import com.vcube.customerportal.service.Customerservice;
//http://localhost:9797/customer/hello
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/customer")
public class CustomerController {
	@Autowired
	Customerservice customerservice;
	@GetMapping("/hello")
	String helloCustomer() {
		return "welcome to my shop";
		
	}
	
	
	//http://locallhost:9797/customer/update/3
	@PutMapping("/update/{id}")
	Customer upadteCustomer(@RequestBody Customer c,@PathVariable Integer id){
		return customerservice.updateCustomerInfo(c, id);
		
	}
	//http://locallhost:9797/customer/getcustomerss/3
	@GetMapping("/getcustomerss/{id}")
	Customer getCustomer(@PathVariable Integer id) {
		return customerservice.getCustomerById(id);
	}
	
	
	//http://localhost:9797/customer/getcustomers
	@GetMapping("/getcustomers")
	List<Customer>getCustomerList(){
		return customerservice.getAllCustomerInfo();
	}
	
	
	//http://localhost:9797/customer/hello
@PostMapping("/createCus")
  Customer createCustomer(@RequestBody Customer c) {
	return customerservice.createCustomerInfo(c);
	
}


//http://localhost:9797/customer/delete/1
@DeleteMapping("/delete/{id}")
String deleteCustomer(@PathVariable Integer id) {
	customerservice.deleteCustomerById(id);
	return "custmer deleted sucessfull";
}
}
