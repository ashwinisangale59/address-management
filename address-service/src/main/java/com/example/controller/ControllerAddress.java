package com.example.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.EntityAddress;
import com.example.service.AddressService;

@RestController
@RequestMapping("/addresses")
public class ControllerAddress {

	@Autowired
	private AddressService addressService;

	@PostMapping("/address")
	public ResponseEntity<EntityAddress> createAddress(@Valid @RequestBody EntityAddress address) {
		return new ResponseEntity<>(addressService.saveAddress(address), HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	public ResponseEntity<EntityAddress> getAddress(@PathVariable Long id) {
		return ResponseEntity.ok(addressService.getAddressById(id));
	}

	@GetMapping("/all")
	public ResponseEntity<List<EntityAddress>> getAll() {

		return ResponseEntity.ok(addressService.getAllData());
	}

	@PutMapping("/Id")
	public EntityAddress upadateAddress(@PathVariable Long id, EntityAddress entityAddress) {

		return addressService.update(id, entityAddress);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteAddress(@PathVariable Long id) {
		addressService.deleteById(id);
		return ResponseEntity.ok("Address deleted successfully with id: " + id);
	}

}
