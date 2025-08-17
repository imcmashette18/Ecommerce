package com.ecommerce.project.service;

import com.ecommerce.project.entities.Address;

public interface AddressService {
	
	Address saveAddress(Address address);
	
	Address findAddress(int id);
}
