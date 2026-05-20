package com.arrays;

public class Test18 {

	public static void main(String[] args) {
		int[] a = { 10, 6, 3, 2, 20, 10, 6, 3 };

		for (int i = 0; i < a.length; i++) {
			boolean seenbefore = false;
			boolean seenafter = false;
			for (int j = 0; j < i; j++) {
				if (a[i] == a[j]) {
					seenbefore = true;
					break;
				}
			}

			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) {
					seenafter = true;
					break;
				}
			}

			if (!seenbefore && !seenafter) {
				System.out.println("Non-Repeated value:" + a[i]);
				break;
			}

		}
	}

}
