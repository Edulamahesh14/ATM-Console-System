package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class MainMobile {

	public static void main(String[] args) {
		Mobile m = new Mobile("oneplus", "9d", 1, 56000);
		Mobile m1 = new Mobile("oneplus Node", "11d", 2, 62000);
		Mobile m2 = new Mobile("Iphone", "17", 3, 156000);
		Mobile m3 = new Mobile("Vivo", "v6", 4, 30000);
		Mobile m4 = new Mobile("Oppo", "8pc", 5, 56000);

		List<Mobile> mobileList = new ArrayList<>();
		mobileList.add(m);
		mobileList.add(m1);
		mobileList.add(m2);
		mobileList.add(m3);
		mobileList.add(m4);

		Comparator<Mobile> cmp = new Comparator<>() {

			@Override
			public int compare(Mobile o1, Mobile o2) {
				if (o1.getPrice() < o2.getPrice()) {
					return -1;
				} else if (o1.getPrice() > o2.getPrice()) {
					return 1;
				} else {
					return 0;
				}
			}

		};

		Collections.sort(mobileList, cmp);

		Iterator<Mobile> itr = mobileList.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}

}
