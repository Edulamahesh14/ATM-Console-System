package com.inheritance;

class Customer {
	String cname;
	int age;

	@Override
	public String toString() {
		return "Customer [cname=" + cname + ", age=" + age + "]";
	}

}

public class TestDemo5 {

	public static void main(String[] args) {
		Customer c = new Customer();
		System.out.println(c);
	}

}
