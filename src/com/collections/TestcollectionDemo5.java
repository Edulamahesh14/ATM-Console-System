package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestcollectionDemo5 {

	public static void main(String[] args) {
		Collection<String> c1 = new ArrayList<>();
//		c1.add("apple");
//		c1.add("Banana");
		System.out.println(c1.hashCode());

		Collection<String> c2 = new ArrayList<>();
		c2.add("apple");
		System.out.println(c2.hashCode());

		System.out.println(c1.equals(c2));// true

		if (!c1.isEmpty()) {
			System.out.println("c1 is not empty");
		} else {
			c1.add("Orange");
		}

		System.out.println(c1);
	}

}
