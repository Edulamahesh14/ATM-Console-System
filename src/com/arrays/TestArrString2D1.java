package com.arrays;

public class TestArrString2D1 {

	public static void main(String[] args) {

		String[][] names = { { "reddy", "ram", "suresh" }, { "mahesh", "kiran", "nani", "nari" },
				{ "krishna", "shiva" } };

		// Represent
		for (String[] name : names) {
			for (int j = 0; j < name.length; j++) {
				System.out.print(name[j] + " ");
			}
			System.out.println();
		}
	}

}
