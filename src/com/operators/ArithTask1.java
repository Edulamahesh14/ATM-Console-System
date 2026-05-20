package com.operators;

public class ArithTask1 {

	public static void main(String[] args) {
		byte a = 126;
		byte b = 126;

		short p = 32767;
		short q = 32767;

        int c = 234567;
        int d = 234567;

        long r = 994918208;
        long s = 994918208;

        float f = 10.54545454f;
        float f1 = 10.2738374f;

        double d1 = 10.28291003874d;
        double d2 = 23.99182737283d;

		System.out.println("Arithmatic opertor with Byte");
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);

		System.out.println("Arithmatic opertor with Short");
		System.out.println(p+q);
		System.out.println(p-q);
		System.out.println(p*q);
		System.out.println(p/q);
		System.out.println(p%q);


		System.out.println("Arithmatic opertor with int");
		System.out.println(c+d);
		System.out.println(c-d);
		System.out.println(c*d);
		System.out.println(c/d);
		System.out.println(c%d);

		System.out.println("Arithmatic opertor with Long");
		System.out.println(r+s);
		System.out.println(r-s);
		System.out.println(r*s);
		System.out.println(r/s);
		System.out.println(r%s);


		System.out.println("Arithmatic opertor with float");
		System.out.println(f+f1);
		System.out.println(f-f1);
		System.out.println(f*f1);
		System.out.println(f/f1);
		System.out.println(f%f1);

		System.out.println("Arithmatic opertor with double");
		System.out.println(d+d1);
		System.out.println(d-d1);
		System.out.println(d*d1);
		System.out.println(d/d1);
		System.out.println(d%d1);
	}

}
