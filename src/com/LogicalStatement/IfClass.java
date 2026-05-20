package com.LogicalStatement;
import java.util.Scanner;

public class IfClass {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the year:");
        int n = sc.nextInt();
        if(n==2025) {
        	System.out.println("true");
        }else {
        	System.out.println("false");
        }
	}

}
