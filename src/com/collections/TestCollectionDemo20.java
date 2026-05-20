package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
//input:java is simple
//output:j=1,a=2,v=1,i=2,s=2,m=1,p=1,l=1;e=1

public class TestCollectionDemo20 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String name:");
		String str = sc.nextLine();
		Map<Character, Integer> map = new HashMap<>();

		char[] ch = str.toCharArray();

		for (char c : ch) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}
		}
		System.out.println(map);
	}

}
