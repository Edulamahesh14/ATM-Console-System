package com.inheritance;

public class TestDemo2 {

	@Override
	public String toString() {
		return "java is simple";
	}

	public static void main(String[] args) {
		TestDemo2 t2 = new TestDemo2();

		System.out.println(t2.getClass());// class com.inheritance.TestDemo2
		System.out.println(t2.getClass().getName());// com.inheritance.TestDemo2

		System.out.println(t2.toString());

		System.out.println(t2.hashCode());// 1159190947

	}

}
