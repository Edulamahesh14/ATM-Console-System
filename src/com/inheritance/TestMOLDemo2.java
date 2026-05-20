package com.inheritance;

//priority)=byte->short->int->long->float->double
public class TestMOLDemo2 {

	public static void main(String[] args) {
		System.out.println("Main method started!!");
		TestMOLDemo2 t1 = new TestMOLDemo2();
//		t1.addition();
//		t1.addition(100);
		t1.addition('F');
		t1.addition(65);
//		t1.addition(100, 200);
	}

	void addition() {
		System.out.println("no arg method called!!");
	}

	void addition(char c) {
		System.out.println("char method called!!");
	}

	int addition(int a) {
		System.out.println("One int arg method called!!");
		int b = 100;
		int sum = a + b;
		return sum;
	}

	float addition(float a) {
		System.out.println("One float arg method called!!");
		int b = 100;
		float sum = a + b;
		return sum;
	}

	int addition(int a, int b) {
		System.out.println("Two int arg method called!!");
		int sum = a + b;
		return sum;
	}

	float addition(int a, float b) {
		System.out.println("One int,one float arg method called!!");
		float sum = a + b;
		return sum;
	}

	float addition(float a, int b) {
		System.out.println("One float,one int arg method called!!");
		float sum = a + b;
		return sum;
	}

	float addition(float a, float b) {
		System.out.println("two floats arg method called!!");
		float sum = a + b;
		return sum;
	}

}
