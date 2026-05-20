package com.operators;

import java.util.Scanner;
public class BitwiseTask5 {

	public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.println("enter a value");
     int a = sc.nextInt();

     System.out.println("enter b value");
     int b = sc.nextInt();

     int x= a^b;
     if(x>0 && (x & (x-1))==0) {
    	 System.out.println(" differ by exactly one bit");
     }
     else {
    	 System.out.println("differ by more than one bit");
     }

	}

}
