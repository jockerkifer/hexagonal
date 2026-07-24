package com.kifer.hexagonal.adapters.out;

import org.springframework.stereotype.Component;
import com.kifer.hexagonal.adapters.out.client.FindAddressByZipCodeClient;
import com.kifer.hexagonal.adapters.out.client.mapper.AddressREsponseMapper;
import com.kifer.hexagonal.application.core.domain.Address;
import com.kifer.hexagonal.application.ports.out.FindAddressZipCodeOutputPort;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class FindAddressByZipCodeAdapter implements FindAddressZipCodeOutputPort {

	private final FindAddressByZipCodeClient findAddressByZipCodeClient;
	private final AddressREsponseMapper addressResponseMapper;
	
	@Override
	public Address find(String zipCode) {
		var addressResponse = findAddressByZipCodeClient.find(zipCode);
		return addressResponseMapper.toAddress(addressResponse);
	}

}
