package com.stringhandling;

public class TestStrDemo18 {
	int id = 123;
	String name = "mahesh";

	@Override
	public String toString() {
		return "ID:" + id + "Name:" + name;
	}

	public static void main(String[] args) {

		int a = 100;
		String s = String.valueOf(a);// converting int to string
		System.out.println(s + 200);

		String s2 = "500";
		int a2 = Integer.parseInt(s2);// onject datatypes (or) wrapper object classes
		System.out.println(a2 + 500);// converting String to int

		long l1 = Long.parseLong(s2);// coverting String to long
		System.out.println(1 + 15000000L);

		TestStrDemo18 t = new TestStrDemo18();
		System.out.println(t);

		String str = "String handling is simple";
		char[] chArr = str.toCharArray();

		for (char ca : chArr) {
			System.out.print(ca + " ");
		}

	}

}
