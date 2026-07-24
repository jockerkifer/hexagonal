package com.kifer.hexagonal.application.core.domain;

public class Customer {
	
	public Customer() {
		this.isValidCpf = false;
	}
	
	public Customer(String id, Address address, String cpf,Boolean isValidCpf) {
		this.id=id;
		this.address=address;
		this.cpf = cpf;
		this.isValidCpf = isValidCpf;
	}
	
	private String id;
	private Address address;
	private String cpf;
	private Boolean isValidCpf;
	
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public Address getAddress() {
		return address;
		
	}
	
	public void setAddress(Address address) {
		this.address=address;
	}
	
	public String getCpf() {
		return cpf;
	}
	
	public void setCpf(String cpf) {
		this.cpf=cpf;
	}
	
	public Boolean getisValidCpf() {
		return isValidCpf;
	}
	
	public void setisValidCpf(Boolean isValidCpf) {
		this.isValidCpf = isValidCpf;
	}
	
	

}
