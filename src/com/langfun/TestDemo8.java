package com.langfun;

public class TestDemo8 {
    //variables(static+Instance)
	static int a;
	String b;
	public static void main(String[] args) {
	   System.out.println("Main method called");
	   System.out.println(a);
	   TestDemo8 s = new TestDemo8();
	   System.out.println(s.b);

	}

}
