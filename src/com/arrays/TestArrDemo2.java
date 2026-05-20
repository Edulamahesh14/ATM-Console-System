package com.arrays;

public class TestArrDemo2 {

	public static void main(String[] args) {
		String[] name = new String[4];

		name[0] = "Mahesh";
		name[1] = "suresh";
		name[2] = "Ganesh";

		for (String element : name) {
			System.out.println(element);
		}
	}

}
