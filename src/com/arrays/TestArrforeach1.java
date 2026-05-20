package com.arrays;

public class TestArrforeach1 {

	public static void main(String[] args) {
		String[] names = { "mahesh", "suresh", "naresh", "Srinivas" };
		// based on for-each-loop
		for (String name : names) {
			if (name.startsWith("S")) {
				System.out.println("Start With:" + name + " ");
			}
			if (name.endsWith("s")) {
				System.out.println("Ends with:" + name + " ");
			}

			if (name.toUpperCase().contains("SU")) {
				System.out.println(name);
			}

		}
	}

}
