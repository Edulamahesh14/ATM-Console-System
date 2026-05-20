package com.arrays;

import java.util.HashSet;
import java.util.Set;

public class DuplicateWithHashSet {
//when there is more then three repeated values then we have to use Hashmap in collections
	public static void main(String[] args) {
		int[] a = { 20, 20, 30, 10, 40, 40, 40, 50 };
		System.out.println("***************BruteForce*******************");
		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) {
					System.out.print(a[j] + " ");
				}
			}
		}
		System.out.println();

		System.out.println("***************Set*******************");
		Set<Integer> s = new HashSet<>();
		for (int a1 : a) {
			if (s.add(a1)) {
				System.out.print(a1 + " ");
			}
		}
	}

}
