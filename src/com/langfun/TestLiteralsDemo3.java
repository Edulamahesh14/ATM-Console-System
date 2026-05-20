package com.langfun;
import java.math.BigDecimal;
import java.math.BigInteger;
public class TestLiteralsDemo3 {
     String s;
     TestLiteralsDemo3 t;
     BigInteger b;
     BigDecimal b1;
	public static void main(String[] args) {
		char c= 'S';
		char c1= 65534;
		char c2 = '\u0034';

		String s1=null;
		System.out.println(s1);

		System.out.println(c);
		System.out.println(c1);
		System.out.println(c2);

		String s= "java";
		System.out.println(s);

		String name1 = new String("java1");//string object with string literals
		System.out.println(name1);

		TestLiteralsDemo3 t = new TestLiteralsDemo3();
		System.out.println(t.s);
		System.out.println(t.t);
		System.out.println(t.b);
		System.out.println(t.b1);


	}

}
