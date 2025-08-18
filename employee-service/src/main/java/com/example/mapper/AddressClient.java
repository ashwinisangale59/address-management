package com.example.mapper;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.dto.AddressDTO;
import com.example.entity.EntityAddress;

@FeignClient(name = "address-service")
public interface AddressClient {

    @GetMapping("/address/{id}")
    EntityAddress getAddressById(@PathVariable Long id);
}

