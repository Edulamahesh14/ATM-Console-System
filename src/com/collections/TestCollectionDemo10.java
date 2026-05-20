package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestCollectionDemo10 {

	public static void main(String[] args) {
		List<String> Veggies = new ArrayList<>();

		Veggies.add("Tamato");
		Veggies.add("Potato");
		Veggies.add("Brinjal");
		Veggies.add("Carroit");
		Veggies.add("Banana");

		List<String> fruits = new ArrayList<>();

		fruits.add("Apple");
		fruits.add("Orange");
		fruits.add("Banana");
		fruits.add("watermelon");

		Veggies.retainAll(fruits);

//		System.out.println("Get the object of string:" + Veggies.get(2));// Brinjal
		System.out.println("***********Representing Veggies*****************");
		Iterator<String> itr = Veggies.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

//		for (String veg : Veggies) {
//			System.out.println(veg);
//		}

//		for (int i = 0; i < Veggies.size(); i++) {
//			System.out.println(Veggies.get(i));
//		}

	}

}
