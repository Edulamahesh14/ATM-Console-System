package com.oopsTask;

public class Employee {
	private int empId = 101;
	private String empName = "Ravi";
	private double salary;

	public void setempId(int empId) {
		this.empId = empId;
	}

	public int getempId() {
		return empId;
	}

	public void setempName(String empName) {
		this.empName = empName;
	}

	public String getempName() {
		return empName;
	}

	public void setSalary(double salary) {
		if (salary > 0) {
			this.salary = salary;
		} else {
			System.out.println("Invalid salary" + salary);
		}

	}

	public double getsalary() {
		return salary;
	}
}
