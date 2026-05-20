package com.stringhandling;

public class TestStrDemo11 {

	public static void main(String[] args) {

		char[] ch = { 'A', 'P', 'P', 'L', 'I', 'C', 'A', 'T', 'I', 'O', 'N' };

		System.out.println(ch);

		String s = String.copyValueOf(ch);
		System.out.println(s);

		String[] names = { "Navya", "Sowmya", "Amrun", "Deepthi", "Sowjanya", "meghana" };

		for (String name : names) {
			if (name.endsWith("ya") && name.toLowerCase().startsWith("so")) {
				System.out.println(name);

			}
		}
	}

}
