package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo1 {

	public static void main(String[] args) {
		// ArrayList is raw type
		// Reference to generic type ArrayList<E> should be parameterized
		Collection<Integer> c = new ArrayList<>();
		c.add(101);
		c.add(102);
		c.add(101);
		c.add(103);
		c.add(104);
		c.add(null);
		c.add(null);
		c.add(102);

		System.out.println(c);

	}

}
