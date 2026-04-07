package com.srushti.mall.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.srushti.mall.entity.ShopOwner;
import com.srushti.mall.repository.ShopOwnerRepo;

@Service
public class ShopOwnerService {

	@Autowired
	private ShopOwnerRepo shopOwnerRepo;

	// create
	public ShopOwner addShopOwner(ShopOwner s) {
		return shopOwnerRepo.save(s);
	}

	// read
	public List<ShopOwner> getAllShopOwners() {
		return (List<ShopOwner>) shopOwnerRepo.findAll();
	}

	// delete
	public void deleteShopOwner(Integer id) {
		shopOwnerRepo.deleteById(id);
	}
}
