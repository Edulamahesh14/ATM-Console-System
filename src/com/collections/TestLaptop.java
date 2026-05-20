package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class TestLaptop {

	public static void main(String[] args) {
		Laptop l1 = new Laptop("DELL", 4, 55000);
		Laptop l2 = new Laptop("ASUS", 8, 55000);
		Laptop l3 = new Laptop("Lenova", 16, 65000);
		Laptop l4 = new Laptop("MAc", 4, 160000);
		Laptop l5 = new Laptop("Hp", 12, 120000);

		List<Laptop> lapList = new ArrayList<>();
		lapList.add(l1);
		lapList.add(l2);
		lapList.add(l3);
		lapList.add(l4);
		lapList.add(l5);

		Iterator<Laptop> il = lapList.iterator();
		while (il.hasNext()) {
			System.out.println(il.next());
		}

		Collections.sort(lapList);

	}

}
