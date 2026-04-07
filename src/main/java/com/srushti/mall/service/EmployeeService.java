package com.srushti.mall.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.srushti.mall.entity.Employee;
import com.srushti.mall.repository.EmployeeRepo;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepo employeeRepo;

	// create
	public Employee addEmployee(Employee e) {
		return employeeRepo.save(e);
	}

	// read
	public List<Employee> getAllEmployees() {
		return (List<Employee>) employeeRepo.findAll();
	}

	// delete
	public void deleteEmployee(Integer id) {
		employeeRepo.deleteById(id);
	}
}
