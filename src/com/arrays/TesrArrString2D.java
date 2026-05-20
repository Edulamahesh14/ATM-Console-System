package com.arrays;

public class TesrArrString2D {

	public static void main(String[] args) {
		String[][] p = new String[4][4];

		// 0 1 2 3
		// 0 1 2 3

		// 00 01 02 03
		// 10 11 12 12
		// 20 21 22 23
		// 30 31 32 33

		p[0][0] = "You";
		p[1][1] = "Mother";
		p[2][2] = "fucker";
		p[3][3] = "fuckoff";

		// represent
		for (String[] element : p) {
			for (int j = 0; j < element.length; j++) {
				System.out.print(element[j] + " ");
			}
			System.out.println();
		}

	}

}
