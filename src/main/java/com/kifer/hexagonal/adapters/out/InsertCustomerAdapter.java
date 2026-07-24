package com.kifer.hexagonal.adapters.out;

import org.springframework.stereotype.Component;
import com.kifer.hexagonal.adapters.out.repository.CustomerRepository;
import com.kifer.hexagonal.adapters.out.repository.mapper.CustomerEntityMapper;
import com.kifer.hexagonal.application.core.domain.Customer;
import com.kifer.hexagonal.application.ports.out.InsertCustomerOutputPort;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class InsertCustomerAdapter implements InsertCustomerOutputPort {

	private final CustomerRepository customerRepository;
	private final CustomerEntityMapper customerEntityMapper; 
	
	@Override
	public void insert(Customer customer) {
		var customerEntity = customerEntityMapper.toCustomerEntity(customer);		
		customerRepository.save(customerEntity);
	}

}
