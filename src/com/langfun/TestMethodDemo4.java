package com.langfun;
import java.util.Scanner;

//no return type with arguments
public class TestMethodDemo4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the i value:");
		int i = sc.nextInt();

		System.out.println("Enter the j value:");
		int j = sc.nextInt();

		//calling the method
		addition(i,j);//call by value
	}

	static void addition(int i, int j) {
		System.out.println("In addition method with no args");
		int k = i+ j;
		System.out.println("Sum of the numbers:" + k);
	}

}
