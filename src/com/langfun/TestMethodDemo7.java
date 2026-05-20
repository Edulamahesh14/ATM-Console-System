package com.langfun;

import java.util.Scanner;
public class TestMethodDemo7 {

   static int addition(int a, int b) {

	  int sum = a+b;
	   return sum;
	}

   static int subtraction(int a, int b) {

		  int sub = a-b;
		   return sub;
		}
	public static void main(String[] args) {
       System.out.println("main method called!");
       disply();
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter a value:");
       int a = sc.nextInt();

       System.out.println("Enter b value:");
       int b = sc.nextInt();

      int add= addition( a, b);
      int sub= subtraction( a, b);

       System.out.println("addition of the two numbers:"+add);
       System.out.println("subtraction of the two numbers:"+sub);

	}

	static void disply(){
		System.out.println("display method called!");
		System.out.println(addition(100,200));
	}

}
