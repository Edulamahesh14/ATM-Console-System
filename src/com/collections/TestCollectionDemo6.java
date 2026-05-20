package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo6 {

	public static void main(String[] args) {
		Collection<Integer> cl = new ArrayList<>();
		cl.add(100);
		cl.add(300);
		cl.add(500);
		cl.add(700);
		cl.add(900);
		cl.add(200);
		cl.add(null);
		cl.add(null);
		cl.add(null);
		cl.add(900);
		cl.add(200);

		Object[] arrobj = cl.toArray();

		for (Object obj : arrobj) {
			System.out.println(obj);
		}

		int[] n = { 10, 20, 30 };
		String s = "srikanth java";

		System.out.println("***********************");

		System.out.println(n.length);

		System.out.println(s.length());

		System.out.println(cl.size());

		// iterating using iterator
		Iterator<Integer> itr = cl.iterator();

		// Returns true if the iteration has more elements.
		while (itr.hasNext()) {
			// Returns the next element in the iteration.
			System.out.println(itr.next());
		}

//		for (Integer il : cl) {
//			System.out.println(il);
//		}
	}

}
