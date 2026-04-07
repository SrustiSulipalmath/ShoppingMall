package com.srushti.mall.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.srushti.mall.entity.Admin;
import com.srushti.mall.repository.AdminRepo;

@Service
public class AdminService {

	@Autowired
	private AdminRepo adminRepo;

	// create
	public Admin addAdmin(Admin a) {
		return adminRepo.save(a);
	}

	// read
	public List<Admin> getAllAdmins() {
		return (List<Admin>) adminRepo.findAll();
	}

	// delete
	public void deleteAdmin(Integer id) {
		adminRepo.deleteById(id);
	}
}
