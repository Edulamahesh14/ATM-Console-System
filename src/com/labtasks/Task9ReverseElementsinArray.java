package com.labtasks;

public class Task9ReverseElementsinArray {

	public static void main(String[] args) {
		int[] a = { 21, 78, 9000, -18, 508 };

		for (int arr : a) {
			int rev = 0;
			int rem = 0;
			while (arr != 0) {
				rem = arr % 10;
				rev = rev * 10 + rem;
				arr = arr / 10;
			}
			System.out.print(rev + " ");
		}
	}
}
