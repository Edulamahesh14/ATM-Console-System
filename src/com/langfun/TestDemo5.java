package com.langfun;

public class TestDemo5 {
	static TestDemo5 t = new TestDemo5();
	static void method3() {
		System.out.println("static1 method3 called");

		t.method4();
	}
	 static void method1() {
		System.out.println("Static method1 called");

		t.method2();
	}

	 void method2() {
		System.out.println("Instance method2 called");
		method3();
	}

	  void method4() {
		 System.out.println("instance1 method4 called");

	 }

	public static void main(String[] args) {
    System.out.println("Main method is started");
    method1();
	}


}
