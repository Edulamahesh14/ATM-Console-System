package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestCollectionDemo11 {

	public static void main(String[] args) {
		List<String> Veggies = new ArrayList<>();

		Veggies.add("Tamato");
		Veggies.add("Potato");
		Veggies.add("Brinjal");
		Veggies.add("Carroit");
		Veggies.add("Banana");

		Collections.sort(Veggies);

//		List VeggiesSubList = Veggies.subList(2, 5);
//		System.out.println(VeggiesSubList);
		System.out.println(Veggies);

	}

}
