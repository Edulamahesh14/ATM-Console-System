package com.collections;

import java.util.NavigableSet;
import java.util.TreeSet;

public class TestCollectionDemo18 {

	public static void main(String[] args) {
		NavigableSet<Integer> ns = new TreeSet<>();
		ns.add(1000);
		ns.add(500);
		ns.add(700);
		ns.add(200);
		ns.add(900);

		System.out.println(ns.floor(300));
		System.out.println(ns.ceiling(800));
		System.out.println(ns.higher(500));
		System.out.println(ns.lower(900));
		System.out.println(ns);
	}

}
