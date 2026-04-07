package com.srushti.mall.repository;

import org.springframework.data.repository.CrudRepository;
import com.srushti.mall.entity.Customer;

public interface CustomerRepo extends CrudRepository<Customer, Integer> {
}
