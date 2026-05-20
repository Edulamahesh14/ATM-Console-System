package com.abstractClass;

public abstract class Employee implements Workable {
	int empId;
	String name;
	double salary;

	public Employee(int empId, String name, double salary) {
		super();
		this.empId = empId;
		this.name = name;
		this.salary = salary;
	}

	public void displayEmployeeInfo() {
		System.out.println("Employee EmpId:" + empId);
		System.out.println("Employee Name:" + name);
		System.out.println("Employee Salary:" + salary);
	}

	public abstract double calculateBonus();
}

class Developer extends Employee {
	String programmingLanguage;

	public Developer(int empId, String name, double salary, String programmingLanguage) {
		super(empId, name, salary);
		this.programmingLanguage = programmingLanguage;
	}

	@Override
	public void work() {
		System.out.println("Developer write the code");
	}

	@Override
	public double calculateBonus() {
		return salary * 1.20;
	}
}

class Manager extends Employee {
	int teamSize;

	public Manager(int empId, String name, double salary, int teamSize) {
		super(empId, name, salary);
		this.teamSize = teamSize;
	}

	@Override
	public double calculateBonus() {
		return salary * 1.30;
	}

	@Override
	public void work() {
		System.out.println("Manager manage the teams");
	}
}
