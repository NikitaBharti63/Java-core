package com.hashmap.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Main {

	public static void main(String[] args) {
		Map<Integer, Employee> employees = new HashMap<>();
		employees.put(101, new Employee(101, "Rahul", "9876543321", 1500));
		employees.put(120, new Employee(120, "Amit", "6883958392", 2500));
		employees.put(145, new Employee(145, "Sumit", "9029198751", 1800));
		employees.put(155, new Employee(155, "Vinay", "9876543367", 1700));

		/*for (Employee employee : employees.values()) {
			if (employee.getEmployeeId() >= 100 && employee.getEmployeeId() <= 150 && employee.getSalary() >= 1000
					&& employee.getSalary() <= 2000) {
				System.out.println(employee);
		 * 
		 * } }
		 */
		// Optimize the employee id by search;
		for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {

			int id = entry.getKey();
			Employee employee = entry.getValue();

			if (id >= 100 && id <= 150 && employee.getSalary() >= 1000 && employee.getSalary() <= 2000) {
				System.out.println(employee);
			}
		}

	}

}
