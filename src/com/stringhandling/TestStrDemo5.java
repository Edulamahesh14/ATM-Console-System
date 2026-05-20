package com.stringhandling;

class Employee {
	@Override
	public String toString() {
		return "";// empty space
	}
}

public class TestStrDemo5 {

	public static void main(String[] args) {

		String s1 = new String("Ramesh");// 2 objects
		String s2 = new String("Ramesh");// 1 objects

		String s3 = "Ramesh";// 0 objects

		String s4 = "Ram";
		String s5 = "ram";
		System.out.println(s4 == s5);// false

		TestStrDemo5 t4 = new TestStrDemo5();
		System.out.println(t4);// address of the object

		Thread t = new Thread();
		System.out.println(t);// thread info

		Employee e = new Employee();
		System.out.println(e);// address of the object

		String s = new String();
		System.out.println(s);// empty space

		System.out.println("Hello");
	}

}
