package com.stringhandling;

public class TestStrDemo9 {

	public static void main(String[] args) {
		String str = "Krishna";
		String str1 = "krishnaveni";

		String str2 = "Hello";
		String str3 = "Helli";

		String str4 = "Srikanth";// 83
		String str5 = "srikanth";// 115

		String str6 = "Srikanth";
		String str7 = "Java";

		String str8 = "Edula";
		String str9 = "Mahesh";

		int i = 100;
		String str10 = "Sai";

		System.out.println(str.compareTo(str1));
		System.out.println(str2.compareTo(str3));
		System.out.println(str4.compareToIgnoreCase(str5));
		System.out.println(str6.concat(str7));
		System.out.println(str8 + str9);
		System.out.println(i + str10);

	}

}
