package com.collections;

import java.util.Collections;
import java.util.Vector;

public class TestCollectionDemo13 {

	public static void main(String[] args) {
		Vector<Integer> v = new Vector<>();
//		v.addElement(null);
		v.addElement(100);
		v.addElement(20);
		v.addElement(30);
		v.addElement(87);
		v.addElement(32);

		Collections.sort(v);
		System.out.println(v);
//		Enumeration<Integer> en = v.elements();
//
//		while (en.hasMoreElements()) {
//			System.out.println(en.nextElement());
//		}

//		Iterator<Integer> In = v.iterator();
//		while (In.hasNext()) {
//			System.out.println(In.next());
//			v.addElement(78);
//		}

//		for (int vector : v) {
//			System.out.println(vector);
//			v.addElement(78);
//		}

//		for (int i = 0; i < v.size(); i++) {
//			System.out.println(v.get(i));
//			v.addElement(78);
//		}

	}

}
