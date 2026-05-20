package com.LogicalStatement;

public class WhileTask {

	public static void main(String[] args) {
		int i = 0;
		int a = 0;
		int i1 = 5;
		do {
			System.out.println("Good morning!");
			i1 = i1 + 5;
		} while (i1 < 10);

		while (i < 10) {
			System.out.println("hello");
			i = i + 2;// logic to break condition
		}
	}

}
