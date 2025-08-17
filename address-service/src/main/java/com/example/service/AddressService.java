package com.example.service;

import java.util.List;


import com.example.entity.EntityAddress;

public interface AddressService {
	
	EntityAddress saveAddress(EntityAddress address);

	EntityAddress getAddressById(Long id);

	List<EntityAddress> getAllData();

	public EntityAddress update(Long id, EntityAddress entityAddress);

	void deleteById(Long id);

}
