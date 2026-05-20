package com.arrays;

public class Task9 {

	public static void main(String[] args) {
		int[] a = { 10, 6, 3, 2, 20, 10, 6, 3 };
		boolean alreadyExists = false;
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < i; j++) {// i=1,j=0 i=2,j=0,1 i=3,j=0,1,2 i=4,j=0,1,2,3
				if (a[i] == a[j]) {
					alreadyExists = true;
					break;
				}
			}
			if (!alreadyExists) {
				System.out.print(a[i] + " ");
			}
		}
	}

}
