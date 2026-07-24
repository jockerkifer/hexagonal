package com.kifer.hexagonal.application.ports.out;

import com.kifer.hexagonal.application.core.domain.Address;

public interface FindAddressZipCodeOutputPort {
	
	Address find(String zipCode); 

}
