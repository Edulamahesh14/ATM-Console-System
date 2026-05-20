package com.accessmodifiers02;

import com.accessmodifiers01.TestAccDemo01;

public class TestAccDemo3 extends TestAccDemo01 {

	public static void main(String[] args) {
		TestAccDemo01 t1 = new TestAccDemo01();
//		System.out.println("Accessing default data members within the class !!");
//		System.out.println(t1.id2);
//		System.out.println(t1.name2);
//		t1.method02();

		// Accessing public data members outside of the packages within in the same
		// project
		System.out.println("Accessing public data members within the class !!");
		System.out.println(t1.id3);
		System.out.println(t1.name3);
		t1.method03();

		// Accessing protected data members outside of the packages within in the same
		// project
		TestAccDemo3 t3 = new TestAccDemo3();
		System.out.println("Accessing protected data members outside of the packages within in the same project");
		System.out.println(t3.id4);
		System.out.println(t3.name4);
		t3.method05();

	}

}
