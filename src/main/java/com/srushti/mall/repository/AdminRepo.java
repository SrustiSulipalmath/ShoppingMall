package com.srushti.mall.repository;

import org.springframework.data.repository.CrudRepository;
import com.srushti.mall.entity.Admin;

public interface AdminRepo extends CrudRepository<Admin, Integer> {
}
