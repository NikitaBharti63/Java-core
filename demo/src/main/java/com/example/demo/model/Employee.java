package com.example.demo.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;

import com.example.demo.model.laptops.Laptop;

@Scope("prototype")
public class Employee {

	@Value("${user}")
	private String name;

	@Value("${age}")
	private int age;

	@Value("${salary}")
	private int salary;

	@Value("${role}")
	private String designation;

	@Autowired
	private Address address;

	@Autowired
	@Qualifier("macBook")
	private Laptop laptop;

	Employee() {
		System.out.println("Employee() object created");
	}

	@Override
	public String toString() {
		System.out.println("Employee [name=" + name + ", age=" + age + ", salary=" + salary + ", designation="
				+ designation + ", address=" + address + ", laptop=" + laptop + "]");
		System.out.println(address);
		return designation;

	}

}
