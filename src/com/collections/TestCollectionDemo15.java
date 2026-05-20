package com.collections;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestCollectionDemo15 {

	public static void main(String[] args) {
		List<Integer> al = new CopyOnWriteArrayList<>();
		al.add(10);
		al.add(90);
		al.add(20);
		al.add(30);
		al.add(40);

		Iterator<Integer> it = al.iterator();
		while (it.hasNext()) {
			System.out.println(it.next());
			al.add(500);
		}
		System.out.println(al);

//		for (Integer i : al) {
//			System.out.println(i);
//			al.add(800);
//		}

//		for (int i = 0; i < al.size(); i++) {
//			System.out.println(al.get(i));
//			al.add(679);
//		}

	}

}
