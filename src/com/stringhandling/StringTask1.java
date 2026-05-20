package com.stringhandling;

public class StringTask1 {

	public static void main(String[] args) {
		String s1 = "Java";
		String s2 = "Java";
		String s3 = new String("Java");
		String s4 = new String("Java");

		System.out.println(s1 == s2);// true beacause both address are same scp
		System.out.println(s3 == s4);// true because both address are same heap and scp
		System.out.println(s1 == s3);// false both address are different

		System.out.println(s1.equals(s3));// true both content is same
		System.out.println(s3.equals(s4));// true both content is same

	}

}
