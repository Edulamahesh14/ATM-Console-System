package com.methods;

public class College {
	static String collegeName;
	static void showCollegeName() {
		System.out.println("College Name:"+collegeName);
	}

	public static void main(String[] args) {
		collegeName ="ABC Engineering College";
		showCollegeName();
	}

}
