package com.langfun;

//Integral literals
public class TestLiteralsDemo1 {

	public static void main(String[] args) {
		//Decimal numbers (base10: 0 to 9)
		int a=123;
		int a1=1230;

		//Any numbers starts with 0 that are called octal numbers
		//octal base number (base8 : 0 to 7)
		int a2=0123;
		int a3=0677;

		//Hex Decimal (base16: 0 to 9 and a-f or A-F)
		// (a-f or A-F)-->a=10,b=11.....
		//any number starts with 0x or 0X
		int a4= 0x123;
		int a5=0x12ab;
		int a6=0XDAD;

	//for local variable you must need to specify the value
		System.out.println(a);
		System.out.println(a1);
		System.out.println(a2);
        System.out.println(a3);
        System.out.println(a4);
        System.out.println(a5);
        System.out.println(a6);
	}

}
