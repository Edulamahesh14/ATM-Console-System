package com.stringhandling;

public class TestStrDemo16 {

	public static void main(String[] args) {
		String s = "           mahesh           edula           ";
		System.out.println("The Given String:" + s);
		System.out.println("the updated String:" + s.trim());

		s = s.replaceAll("\\s", "");
		System.out.println("The updated with replace all:" + s.trim());

		String s1 = "abc1234mahesh";
		s1 = s1.replaceAll("\\d", "*");
		System.out.println("The updated with replace all:" + s1.trim());

		String s2 = "abc1234mahesh";
		s2 = s2.replaceFirst("\\d", "");
		System.out.println("The updated with replace all:" + s2);

	}

}
