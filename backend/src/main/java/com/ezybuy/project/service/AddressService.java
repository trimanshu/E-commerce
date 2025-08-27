package com.ezybuy.project.service;

import com.ezybuy.project.entities.Address;

public interface AddressService {
	
	Address saveAddress(Address address);
	
	Address findAddress(int id);
}
