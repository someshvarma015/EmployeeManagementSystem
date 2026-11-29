package com.employee;

public class Employee {
	private int employeeId;
	private String employeeName;
	private String email;
	private String department;
	private double salary;
	
	
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}


	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public void setDepartment(String department) {
		this.department = department;
	}


	public void setSalary(double salary) {
		this.salary = salary;
	}


	public Employee() {
		super();
	}
	


	public int getEmployeeId() {
		return employeeId;
	}


	public String getEmployeeName() {
		return employeeName;
	}


	public String getEmail() {
		return email;
	}


	public String getDepartment() {
		return department;
	}


	public double getSalary() {
		return salary;
	}


	public Employee(int employeeId, String employeeName, String email, String department, double salary) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.email = email;
		this.department = department;
		this.salary = salary;
	}


	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", email=" + email
				+ ", department=" + department + ", salary=" + salary + "]";
	}
	
	
	
}
