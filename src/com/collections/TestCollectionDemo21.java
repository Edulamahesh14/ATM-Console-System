package com.collections;

import java.util.IdentityHashMap;
import java.util.Map;

public class TestCollectionDemo21 {

	public static void main(String[] args) {
		Map<Object, String> map = new IdentityHashMap<>();

		// string literals recently stored values
//		String s = "Java";
//		String s1 = "Java";

		String s = new String("Java");
		String s1 = new String("Java");

		// adding the keys and values to the map
		map.put(s, "is Difficult");
		map.put(s1, "is simple");

		System.out.println(map);
	}

}
