package com.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class TestCollectionDemo9 {

	public static void main(String[] args) {

		List<String> al = new ArrayList<>();
		al.add("J2EE");
		al.add("DAO");
		al.add("HTML");
		al.add("JDBC");
		al.add("Spring");

//		Iterator<String> itr = al.iterator();
//		while (itr.hasNext()) {
//			System.out.println(itr.next());
//		}

		System.out.println("****************");

		ListIterator<String> litr = al.listIterator();
		while (litr.hasNext()) {
			System.out.println(litr.next());
		}
		System.out.println("******************");
		while (litr.hasPrevious()) {
			System.out.println(litr.previous());
		}

	}

}
