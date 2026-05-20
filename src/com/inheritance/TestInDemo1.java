package com.inheritance;

class A1 {
	void method1() {
		System.out.println("Hello Method1");
	}

	void method2() {
		System.out.println("Hello Method2");
	}
}

//Single inheritance
class B1 extends A1 {
	void method3() {
		System.out.println("Hello Method3");
	}

	void method4() {
		System.out.println("Hello Method4");
	}
}

//Multi-level inheritance 
class c1 extends B1 {
	void method5() {
		System.out.println("Hello method5");
	}
}

class D1 {
	void method6() {
		System.out.println("Hello method6");
	}
}
//class E1 extends D1,c1{
//	void method7(){
//		System.out.println("Hello method7");
//	}
//}

public class TestInDemo1 {

	public static void main(String[] args) {
		c1 t = new c1();
		t.method1();
		t.method2();
		t.method3();
		t.method4();
		t.method5();
	}

}
