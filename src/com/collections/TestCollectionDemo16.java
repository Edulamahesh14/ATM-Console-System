package com.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class TestCollectionDemo16 {

	public static void main(String[] args) {

		Set<Integer> s1 = new LinkedHashSet<>();
		s1.add(10);
		s1.add(78);
		s1.add(98);
		s1.add(30);
		s1.add(null);

		System.out.println(s1);
		Set<Integer> s = new HashSet<>();
		s.add(10);
		s.add(10);
		s.add(98);
		s.add(30);
		s.add(null);

		System.out.println(s);

	}

}
