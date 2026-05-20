package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo8 {

	public static void main(String[] args) {
		List<String> a2 = new ArrayList<>();
		a2.add("J2SE");
		a2.add("J2EE");
		a2.add("JDBC");

		a2.remove(1);
		System.out.println(a2.remove("J2SE"));

		System.out.println(a2);

		List<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(67);
		al.add(35);

//		al.remove(a2.indexOf(10));

		System.out.println(al.get(2));
		System.out.println(al.set(1, 56));// set will update old value with new value
		System.out.println(al);

	}

}
