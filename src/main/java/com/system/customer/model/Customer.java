package com.system.customer.model;

import com.system.user.User;

public class Customer extends User{
	private String name;
	private String phone;
	private String nic;
	private String address;

	public Customer(int id, String name, String email, String password, String phone, String nic, String address) {
		super(id, email, password); //call the parent constructor
		this.name = name;
		this.phone = phone;
		this.nic = nic;
		this.address = address;
	}

	public String getName() {
		return name;
	}

	public String getPhone() {
		return phone;
	}

	public String getNic() {
		return nic;
	}

	public String getAddress() {
		return address;
	}
	
	@Override
	public String getRole() {
		return "customer";
	}
	
}
