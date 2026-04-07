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

import com.srushti.mall.entity.ShopOwner;
import com.srushti.mall.service.ShopOwnerService;

@RestController
@RequestMapping("/shopowner")
public class ShopOwnerController {

	@Autowired
	private ShopOwnerService shopOwnerService;

	@PostMapping("/add")
	public ShopOwner addShopOwner(@RequestBody ShopOwner s) {
		return shopOwnerService.addShopOwner(s);
	}

	@GetMapping("/getall")
	public List<ShopOwner> getAllShopOwners() {
		return shopOwnerService.getAllShopOwners();
	}

	@DeleteMapping("/delete/{id}")
	public void deleteShopOwner(@PathVariable Integer id) {
		shopOwnerService.deleteShopOwner(id);
	}
}
