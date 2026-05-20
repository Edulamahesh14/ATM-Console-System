package com.collections;

import java.util.SortedSet;
import java.util.TreeSet;

public class TestCollectionDemo17 {

	public static void main(String[] args) {

		Employee e1 = new Employee(1, "suresh", 67000, 23, 7878787878L);
		Employee e2 = new Employee(2, "koushik", 37000, 27, 9878787878L);
		Employee e3 = new Employee(3, "ramesh", 97000, 32, 8978787878L);
		Employee e4 = new Employee(4, "mastro", 78000, 53, 998787878L);

		SortedSet<Employee> se = new TreeSet<>();
		se.add(e1);
		se.add(e2);
		se.add(e3);
		se.add(e4);
		System.out.println(se);

//		SortedSet<Integer> se = new TreeSet<>();
//		ss.add(10);
//		ss.add(92);
//		ss.add(67);
//		ss.add(87);
//		ss.add(20);
//		ss.add(40);
//
//		System.out.println(ss.first());
//		System.out.println(ss.last());
//		System.out.println(ss.headSet(50));
//		System.out.println(ss.tailSet(40));
//		System.out.println(ss.subSet(10, 40));
//		System.out.println(ss);
	}

}
