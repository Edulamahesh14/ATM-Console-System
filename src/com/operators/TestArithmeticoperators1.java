package com.operators;

import java.util.Scanner;
public class TestArithmeticoperators1 {

	public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      System.out.println("Enter a value:");
      int a = sc.nextInt();

      System.out.println("Enter b value");
      int b = sc.nextInt();

      System.out.println("Addition:"+ (a+b));
      System.out.println("Addition:"+ a+b);

      System.out.println("Subtraction:"+ (a-b));
      System.out.println("Multiplication:"+ (a*b));

      System.out.println("Divided:"+ (a/b));
      System.out.println("Modulus:"+ (a%b));

      int p = 15;
      int q = 4;
      System.out.println("modulus:"+p%q);
      System.out.println("Divided:"+p/q);


      int x = 5;
      x = x++ + ++x;
      System.out.println(x);
	}

}
