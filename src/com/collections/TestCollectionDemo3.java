package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo3 {

	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<>();
		boys.add("suresh");
		boys.add("Adhithya");
		boys.add("nagesh");
		boys.add("Akhil");
		boys.add("Rithwik");

		Collection<String> girls = new ArrayList<>();
		girls.add("Supriya");
		girls.add("Prashu");
		girls.add("Sravya");
		girls.add("niharika");

		Collection<String> students = new ArrayList<>();
		students.addAll(boys);
		students.addAll(girls);

		System.out.println(students);
		System.out.println(students.contains("Sravya"));

//		boys.clear();// remove all data present in the boys
		students.removeAll(boys);
		System.out.println(boys);// []
		System.out.println(students.containsAll(boys));

	}

}
