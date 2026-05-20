package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo7 {

	public static void main(String[] args) {
		List<Integer> a2 = new ArrayList<>();
		a2.add(10);// 0
		a2.add(18);// 1
		a2.add(56);// 2
		a2.add(4, 100);// IndexOutofBounceException

		System.out.println(a2);

		List<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(19);
		al.add(80);
		al.add(20);
		al.add(12);
		al.add(22);
		al.add(1, 55);
		al.add(4, 89);
		System.out.println(al);

		List<Integer> al1 = new ArrayList<>();
		al1.add(78);
		al1.add(94);
		al1.add(67);
		al1.add(35);

		al1.addAll(1, al);

		System.out.println(al1);

	}

}
