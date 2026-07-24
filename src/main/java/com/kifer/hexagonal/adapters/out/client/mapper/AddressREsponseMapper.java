package com.kifer.hexagonal.adapters.out.client.mapper;

import org.mapstruct.Mapper;

import com.kifer.hexagonal.adapters.out.client.response.AddressResponse;
import com.kifer.hexagonal.application.core.domain.Address;

@Mapper(componentModel = "spring")
public interface AddressREsponseMapper {
	
	Address toAddress(AddressResponse addressResponse);

}
