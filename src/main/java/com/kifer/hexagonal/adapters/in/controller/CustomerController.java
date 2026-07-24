package com.kifer.hexagonal.adapters.in.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kifer.hexagonal.adapters.in.controller.request.CustomerRequest;
import com.kifer.hexagonal.application.ports.in.InsertCustomerInputPort;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {
	
	private final InsertCustomerInputPort insertCustomerInputPort;
	
	@PostMapping
	public ResponseEntity<Void> insert(@Valid @RequestBody CustomerRequest customeRequest){
		insertCustomerInputPort
		
	}

}
