package com.datatypes;

public class DataTypesDemo1 {

	public static void main(String[] args) {
		byte b = (byte)128;//byte explicit type casting
		//range ->127

		short s = (short)32768;//short explicit type casting
		//range ->32768


		int a = 65;
		int a1 = 0b1000001;
		int a2 = 0101;
		int a3 = 0x41;


		int i =(int)2147483649L;//we have to keep L
		//Before casting happens, Java tries to treat that number as an int.
		//2147483647-range

		long l = 9949183094L;
		//If a number is larger than int range, Java requires L at the end.
		// 9,223,372,036,854,775,807-range

		float f = 10.533333333333f;
		//About 6–7 decimal digits precision

		double d = 18.23332998110122234455555633222344d;
		//decimal has about 15–16 decimal digits precision

		char c ='B';
		char c1 = 68;
		char c2 = '\u0041';
		char c3 = (char)65;


		//char is the ASCII values representation

		boolean boo = true;
		boolean boo1 = false;

		System.out.println(boo);
		System.out.println(boo1);

		System.out.println(c);
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);

		System.out.println(d);
		System.out.println(f);
		System.out.println(i);
		System.out.println(b);
		System.out.println(s);
		System.out.println(l);

	}

}
