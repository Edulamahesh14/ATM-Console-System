package com.arrays;

public class Task17 {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 3, 2, 1 };

		int start = 0;
		int end = a.length - 1;
		boolean flag = true;

		while (start < end) {
			if (a[start] != a[end]) {
				flag = false;
				break;
			}
			start++;
			end--;
		}

		if (!flag) {
			System.out.println("Not Palindrome");
		} else {
			System.out.println("Palindrome");
		}

	}

}
