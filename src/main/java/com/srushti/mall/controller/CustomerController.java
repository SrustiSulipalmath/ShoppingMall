package com.srushti.mall.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.srushti.mall.entity.Customer;
import com.srushti.mall.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {

	@Autowired
	private CustomerService customerService;

	@PostMapping("/add")
	public Customer addCustomer(@RequestBody Customer c) {
		return customerService.addCustomer(c);
	}

	@GetMapping("/getall")
	public List<Customer> getAllCustomers() {
		return customerService.getAllCustomers();
	}

	@DeleteMapping("/delete/{id}")
	public void deleteCustomer(@PathVariable Integer id) {
		customerService.deleteCustomer(id);
	}

	@PutMapping("/update/{id}")
	public Customer updateCustomer(@PathVariable Integer id, @RequestBody Customer c) {
    	return customerService.updateCustomer(id, c);
	}
}
