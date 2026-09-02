package com.hashmap.example;

/*Given a HashMap containing employee details — Employee ID, Name, Number and Salary 
 * — display employees whose Employee ID is between 100–150 and salary is between 1000–2000.
 */
public class Employee {
	public int employeeId;
	public String name;
	public String number;
	public double salary;

	public Employee(int employeeId, String name, String number, double salary) {
		this.employeeId = employeeId;
		this.name = name;
		this.number = number;
		this.salary = salary;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public String getName() {
		return name;
	}

	public String getNumber() {
		return number;
	}

	public double getSalary() {
		return salary;

	}

	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", name=" + name + ", number=" + number + ", salary=" + salary
				+ "]";
	}
	
	

}
