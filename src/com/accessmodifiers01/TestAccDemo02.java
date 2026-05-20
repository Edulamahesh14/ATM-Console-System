package com.accessmodifiers01;

public class TestAccDemo02 {

	public static void main(String[] args) {
		TestAccDemo01 t1 = new TestAccDemo01();

		// Accessing data from one class to another class is not
		// possible when the data is private
//		System.out.println(t1.id);
//		System.out.println(t1.name);
//        t1.method01();

		// Accessing default data members into a outside of a classes within the package
		System.out.println("Accessing default data members outside of the class within same package !!");
		System.out.println(t1.id2);
		System.out.println(t1.name2);
		t1.method02();

		// Accessing public data members outside of the class within same package
		System.out.println("Accessing public data members outside of the class within same package !!");
		System.out.println(t1.id3);
		System.out.println(t1.name3);
		t1.method03();

		// Accessing protected data members outside of the class within same package
		System.out.println("Accessing protected data members outside of the class within same package !!");
		System.out.println(t1.id4);
		System.out.println(t1.name4);
		t1.method05();
	}

}
