package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.entity.EntityAddress;
import com.example.excpetion.AddressDataNotFoundException;
import com.example.excpetion.AddressNotFoundException;
import com.example.rpo.RepoAddress;

import java.util.List;
import java.util.Optional;

@Service
public class AddressServiceImpl implements AddressService {

	@Autowired
	private RepoAddress repoAddress;

	

	@Override
	public EntityAddress saveAddress(EntityAddress address) {
		return repoAddress.save(address);
	}

	@Override
	public EntityAddress getAddressById(Long id) {
		return repoAddress.findById(id).orElseThrow(() -> new AddressNotFoundException(id));
	}

	@Override
	public List<EntityAddress> getAllData() {
		List<EntityAddress> list = repoAddress.findAll();
		if (list.isEmpty()) {
			throw new AddressDataNotFoundException("No address data found.");
		}
		return list;
	}

	@Override
	public EntityAddress update(Long id, EntityAddress entityAddress) {

		EntityAddress updateAddres = repoAddress.findById(id).orElseThrow(() -> new AddressNotFoundException(id));

		updateAddres.setCountry(entityAddress.getCountry());
		updateAddres.setCity(entityAddress.getCity());
		updateAddres.setStreet(entityAddress.getStreet());
		updateAddres.setState(entityAddress.getState());
		updateAddres.setZipCode(entityAddress.getZipCode());
		return repoAddress.save(updateAddres);
	}

	@Override
	public void deleteById(Long id) {
		EntityAddress address = repoAddress.findById(id).orElseThrow(() -> new AddressNotFoundException(id));

		repoAddress.delete(address);
	}

}
