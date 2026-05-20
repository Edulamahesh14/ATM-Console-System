package com.inheritance;

class Employee {
	int eid;
	double esal;

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called!!");
	}

}

public class TestDemo4 {

	public static void main(String[] args) {
		Employee e1 = new Employee();
		System.out.println(e1);
		System.out.println(e1.hashCode());

		Employee e2 = new Employee();
		System.out.println(e2);
		System.out.println(e2.hashCode());

		Employee e3 = e1;
		new Employee();
		System.gc();

		System.out.println(e1.getClass());
		System.out.println("-------------------");
		System.out.println(e1.equals(e2));
		System.out.println(e1.equals(e3));

	}

}
