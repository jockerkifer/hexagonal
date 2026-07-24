package com.kifer.hexagonal.adapters.out.repository.mapper;

import org.mapstruct.Mapper;
import com.kifer.hexagonal.adapters.out.repository.entity.CustomerEntity;
import com.kifer.hexagonal.application.core.domain.Customer;

@Mapper(componentModel = "spring")
public interface CustomerEntityMapper {
	
	CustomerEntity toCustomerEntity(Customer customer);

}
