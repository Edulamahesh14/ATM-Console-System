package com.LogicalStatement;

import java.util.Scanner;

public class GetAgeInfo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		boolean status = getAge(a);
		if (status) {
			System.out.println("You are Eligible for the Voter Id or Driving License");
		} else {
			System.out.println("Not Eligible for the Voter Id");
		}
	}

	static boolean getAge(int a) {
		boolean flag = false;
		if (a >= 18) {
			flag = true;
		}
		return flag;
	}

}
