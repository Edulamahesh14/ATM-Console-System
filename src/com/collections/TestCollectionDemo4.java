package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Scanner;

public class TestCollectionDemo4 {

	public static void main(String[] args) {

		Collection<String> boys = new ArrayList<>();
		boys.add("mahesh");
		boys.add("suresh");
		boys.add("krishna");
		boys.add("jack");
		boys.add("gardin");
		boys.add("Srikanth C");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name to search:");
		String name = sc.nextLine();

		if (boys.contains(name)) {
			System.out.println("in this collection " + name + " is present");
		} else {
			System.out.println(name + "is not present");
		}

	}

}
