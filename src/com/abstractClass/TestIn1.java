package com.abstractClass;

public interface TestIn1 {
	default public void method1() {
		System.out.println("method1 with TestDemo1");
	}

	default public void method2() {
		System.out.println("method1 with TestDemo1");
	}

	void method3();

	void method4();

	default public void method5() {
		System.out.println("method1 with TestDemo1");
	}

}
