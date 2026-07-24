package com.kifer.hexagonal.application.core.usecase;

import com.kifer.hexagonal.application.core.domain.Customer;
import com.kifer.hexagonal.application.ports.in.InsertCustomerInputPort;
import com.kifer.hexagonal.application.ports.out.FindAddressZipCodeOutputPort;
import com.kifer.hexagonal.application.ports.out.InsertCustomerOutputPort;

public class InsertCustomerUseCase implements InsertCustomerInputPort {
	
	private final FindAddressZipCodeOutputPort findAddressZipCodeOutputPort;
	private final InsertCustomerOutputPort insertCustomerOutputPort;
	
	public InsertCustomerUseCase(FindAddressZipCodeOutputPort findAddressZipCodeOutputPort,
			InsertCustomerOutputPort insertCustomerOutputPort) {
		this.findAddressZipCodeOutputPort = findAddressZipCodeOutputPort;
		this.insertCustomerOutputPort = insertCustomerOutputPort;
	}
	
		
	
	public void insertCustomer(Customer customer, String zipCode) {
		var address = findAddressZipCodeOutputPort.find(zipCode);
		customer.setAddress(address);
		insertCustomerOutputPort.insert(customer);
				
	}


	@Override
	public void insert(Customer customer, String zipCode) {
		var address = findAddressZipCodeOutputPort.find(zipCode);
		customer.setAddress(address);
		insertCustomerOutputPort.insert(customer);		
	}

}
