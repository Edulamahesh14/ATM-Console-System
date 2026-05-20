package com.langfun;

//Floating Literals

//byte->short->char->int->float->doule(small to big)->implicit
public class TestLiteralsDemo2 {

	public static void main(String[] args) {

		float f = 100.5F;
		System.out.println(f);//Implicit type-casting
		float f1 = 123.5F;
		System.out.println(f1);
		float f2 = 0123;
		float f3 = 0123.5F;
//		float f4 = 01230.D;
		float f5 = 01230.0F;
		float f6 = 0x123;
		float f7 = 0xDAD;
		System.out.println(f2);
		System.out.println(f3);
//		System.out.println(f4);
		System.out.println(f5);
		System.out.println(f6);
		System.out.println(f7);
	}

}
