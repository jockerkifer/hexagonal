package com.kifer.hexagonal.application.ports.out;

import com.kifer.hexagonal.application.core.domain.Customer;

public interface InsertCustomerOutputPort {
	
	void insert(Customer customer);

}
