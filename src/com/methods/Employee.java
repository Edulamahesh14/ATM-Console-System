package com.methods;

public class Employee {
	static String name;
	static long salary;
	static String companyName;

	public static void main(String[] args) {
		Employee e1 = new Employee();
		Employee e2 = new Employee();

		e1.name = "Ravi";
		e1.salary = 45600;

		e1.name = "gopi";
		e1.salary = 8999;

		companyName = "TCS";

		System.out.println(e1.name);
		System.out.println(e1.salary);
		System.out.println(e2.name);
		System.out.println(e2.salary);
		System.out.println(companyName);

	}

}
