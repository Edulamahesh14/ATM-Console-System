package com.labtasks;

public class Manager extends Employee {

	public Manager(String employeeName, double salary) {
		this.employeeName = employeeName;
		this.salary = salary;
	}

	@Override
	double calculateBonus() {
		return salary * 0.20;
	}
}
