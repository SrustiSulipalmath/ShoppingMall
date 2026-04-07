package com.srushti.mall.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.srushti.mall.entity.Customer;
import com.srushti.mall.repository.CustomerRepo;

@Service
public class CustomerService {

	@Autowired
	private CustomerRepo customerRepo;

	// create
	public Customer addCustomer(Customer c) {
		return customerRepo.save(c);
	}

	// read
	public List<Customer> getAllCustomers() {
		return (List<Customer>) customerRepo.findAll();
	}

	// delete
	public void deleteCustomer(Integer id) {
		customerRepo.deleteById(id);
	}

	//update
	public Customer updateCustomer(Integer id, Customer updatedCustomer) {
		Customer existingCustomer = customerRepo.findById(id)
			.orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
		
		existingCustomer.setCustomerName(updatedCustomer.getCustomerName());
		existingCustomer.setEmail(updatedCustomer.getEmail());
		existingCustomer.setPhone(updatedCustomer.getPhone());
		existingCustomer.setAddress(updatedCustomer.getAddress());
		
		return customerRepo.save(existingCustomer);
	}
}
