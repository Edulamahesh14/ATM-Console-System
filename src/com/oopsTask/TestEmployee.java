package com.oopsTask;

public class TestEmployee {

	public static void main(String[] args) {
		Employee e = new Employee();

		e.setempId(100);
		e.setempName("Srikanth");
		e.setSalary(-10000);

		System.out.println("Employee ID:" + e.getempId());
		System.out.println("Employee Name:" + e.getempName());
		System.out.println("Salary:" + e.getsalary());

	}

}
