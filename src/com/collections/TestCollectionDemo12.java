package com.collections;

import java.util.LinkedList;
import java.util.List;

public class TestCollectionDemo12 {

	public static void main(String[] args) {
		List<Integer> al = new LinkedList<>();
		al.add(null);
		al.add(20);
		al.add(89);
		al.add(22);
		al.add(10);
		al.add(null);
		al.add(20);
		al.add(89);
		al.add(22);
		al.add(10);

		System.out.println(al);
		System.out.println(al.size());

	}

}
