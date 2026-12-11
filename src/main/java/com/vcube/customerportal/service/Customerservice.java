package com.vcube.customerportal.service;
import java.util.List;

import com.vcube.customerportal.model.Customer;
//what to do
public interface Customerservice {

	//create the data into database
	public abstract Customer createCustomerInfo(Customer c);
	
	//get all customer info
	public abstract List<Customer> getAllCustomerInfo();
	
	//Get one customer info based on ID
	public abstract Customer getCustomerById(Integer id);
	
	//update Customer info
	 Customer updateCustomerInfo(Customer c,Integer id);
	
	//Delete Customer based on Id
	void deleteCustomerById(Integer id);
}
