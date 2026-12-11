package com.vcube.customerportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.customerportal.model.Customer;
import com.vcube.customerportal.repo.CustomerRepo;
@Service
public class CustomerServiceImpl implements Customerservice {
	@Autowired
	CustomerRepo customerRepo;
	

	@Override
	public Customer createCustomerInfo(Customer c) {
		// TODO Auto-generated method stub
		return customerRepo.save(c);
	}

	@Override
	public List<Customer> getAllCustomerInfo() {
		// TODO Auto-generated method stub
		return customerRepo.findAll();//select * from customer,n customers means list<customer>,finaall means
	}

	@Override
	public Customer getCustomerById(Integer id) {
		// TODO Auto-generated method stub
		return customerRepo.findById(id).get();//select * from customer where cid =1;
	}

	@Override
	public Customer updateCustomerInfo(Customer c,Integer id) {
		Customer customerFromDb= getCustomerById(id);//select * from customer where cid =1;
		customerFromDb.setAge(c.getAge());
		customerFromDb.setCity(c.getCity());
		customerFromDb.setEmail(c.getEmail());
		customerFromDb.setFname(c.getFname());
		customerFromDb.setFname(c.getLname());
		customerFromDb.setPhone(c.getPhone());
		customerFromDb.setState(c.getState());
		customerFromDb.setUsername(c.getUsername());
		
		return customerRepo.save(customerFromDb);
	}

	@Override
	public void deleteCustomerById(Integer id) {
		customerRepo.deleteById(id);
		
	}

}
