package com.operators;
import java.util.Scanner;
public class BitwiseTask3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter n value:");
		int n = sc.nextInt();
       System.out.println(n>0 &&(n&(n-1))==0);//if any one of the condition is false then we get false
	}

}
