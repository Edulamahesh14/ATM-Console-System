package com.labtasks;

public class Developer extends Employee {

	public Developer(String employeeName, double salary) {
		this.employeeName = employeeName;
		this.salary = salary;
	}

	@Override
	double calculateBonus() {
		return salary * 0.10;
	}
}
