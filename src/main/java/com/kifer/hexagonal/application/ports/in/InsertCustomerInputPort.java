package com.kifer.hexagonal.application.ports.in;

import com.kifer.hexagonal.application.core.domain.Customer;

public interface InsertCustomerInputPort {
	
	void insert(Customer customer, String zipCode);

}
