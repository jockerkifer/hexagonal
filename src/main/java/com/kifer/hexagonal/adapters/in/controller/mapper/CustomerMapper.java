package com.kifer.hexagonal.adapters.in.controller.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.kifer.hexagonal.adapters.in.controller.request.CustomerRequest;
import com.kifer.hexagonal.application.core.domain.Customer;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
	
	@Mapping(target = "id",ignore = true)
	@Mapping(target = "address",ignore = true)
	@Mapping(target = "isValidCpf",ignore = true)
	Customer toCustomer(CustomerRequest customerRequest);

}
