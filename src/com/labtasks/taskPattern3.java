package com.labtasks;

public class taskPattern3 {

	public static void main(String[] args) {
		int n = 5;
		char c = 'A';

		char ch[] = { 'D', 'H', 'O', 'N', 'I' };
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (i == j || i + j == n - 1) {
					System.out.print(ch[i] + " ");
				} else {
					System.out.print(c + " ");
					c++;
				}
			}
			System.out.println();

		}

	}

}
