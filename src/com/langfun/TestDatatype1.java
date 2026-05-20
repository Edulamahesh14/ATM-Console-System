package com.langfun;
import java.math.BigDecimal;
import java.math.BigInteger;

public class TestDatatype1 {

	String s = "Mahesh"; //string literals
	String s1 = new String("Vcube"); //string objects
    String s3;

    StringBuffer s4 = new StringBuffer("Mahesh14");
    StringBuilder s5 = new StringBuilder("Mahesh31");

    BigInteger b1= new BigInteger("443248976543190");
    BigInteger b2= new BigInteger("5");

    BigDecimal b3 = new BigDecimal(1068635274946239.878293);
    BigDecimal b4 = new BigDecimal(30);


	public static void main(String[] args) {
		TestDatatype1 t1= new TestDatatype1();
		System.out.println(t1.b3.multiply(t1.b4));
        System.out.println(t1.s4);
        System.out.println(t1.s5);

		System.out.println(t1.s);
		System.out.println(t1.s1);
		System.out.println("Hello");
		System.out.println(t1.s3);
		System.out.println(t1.b1);
		System.out.println(t1.b2);
		System.out.println(t1.b1.add(t1.b2));
		System.out.println(10+20);
		System.out.println(t1.b1.multiply(t1.b2));
		System.out.println(t1.b1.divide(t1.b2));
		System.out.println(t1.b1.gcd(t1.b2));

	}

}
