package com.srushti.mall.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.srushti.mall.entity.Admin;
import com.srushti.mall.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private AdminService adminService;

	@PostMapping("/add")
	public Admin addAdmin(@RequestBody Admin a) {
		return adminService.addAdmin(a);
	}

	@GetMapping("/getall")
	public List<Admin> getAllAdmins() {
		return adminService.getAllAdmins();
	}

	@DeleteMapping("/delete/{id}")
	public void deleteAdmin(@PathVariable Integer id) {
		adminService.deleteAdmin(id);
	}
}
