package com.srushti.mall.repository;

import org.springframework.data.repository.CrudRepository;
import com.srushti.mall.entity.Employee;

public interface EmployeeRepo extends CrudRepository<Employee, Integer> {
}
