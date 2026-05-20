package com.operators;

public class ShiftOperator {

	public static void main(String[] args) {
     int a =38;
     int b = 2;

     int x = 50;
     int y = 2;

     int p = 8;
     int q = -8;


     System.out.println(p <<q);


     System.out.println(a << b);
//     System.out.println(a <<< b); error

     System.out.println(x >> y);
     System.out.println(x >>> y);

	}

}
