package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.demo.model.Employee;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		// SpringApplication.run(DemoApplication.class, args);
		//System.out.println("My First Spring boot Application");

		ApplicationContext ctx = SpringApplication.run(DemoApplication.class, args);
		Employee e1 = ctx.getBean(Employee.class);
		System.out.println(e1);

		Employee e2 = ctx.getBean(Employee.class);
		System.out.println(e2);

		Employee e3 = ctx.getBean(Employee.class);
		System.out.println(e3);

	}

}
