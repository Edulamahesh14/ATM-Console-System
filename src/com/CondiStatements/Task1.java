package com.CondiStatements;

//Write a Java program using for loops to find and print all prime numbers between 1 and 20.   
public class Task1 {

	public static void main(String[] args) {
		for (int i = 2; i < 20; i++) {
			boolean isprime = true;
			for (int j = 2; j <= i / 2; j++) {
				if (i % j == 0) {
					isprime = false;
//					System.out.print("not prime:" + i + " ");
					break;
				}
			}
			if (isprime) {
				System.out.print(i + " ");
			}
		}

	}

}
