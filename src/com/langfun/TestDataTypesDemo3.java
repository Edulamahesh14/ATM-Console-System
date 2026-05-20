package com.langfun;

public class TestDataTypesDemo3 {

	Integer i1=10;
	Byte b1 =11;
	Character c= 'c';
	int i2 = i1;

	String s2 = "1900";
	String s3 = "100";

	int a2 = Integer.parseInt(s2);
	int a3 = Integer.parseInt(s3);


	//typecasting
	byte b= (byte)200;//byte can convert to int by using explicit typecasting
	float f1 = 10.5f;//float can convert to double by using implicit typecasting
	double d1 = f1;
	int i = (int)f1;//float can convert to int by using explicit typecasting

	short s1 = b; //byte can convert  it into a short

	float f = 100; //int can convert it into a float

	public static void main(String[] args) {
		TestDataTypesDemo3 t3= new TestDataTypesDemo3();
		System.out.println(t3.i1);
		System.out.println(t3.b1);
		System.out.println(t3.c);

		System.out.println(t3.i2);
		System.out.println(t3.b);
		System.out.println(t3.s1);
		System.out.println(t3.f);
		System.out.println(t3.i);
		System.out.println(t3.d1);
		System.out.println(t3.s2+ t3.s3);
		System.out.println(t3.a2+ t3.a3);
	}

}
