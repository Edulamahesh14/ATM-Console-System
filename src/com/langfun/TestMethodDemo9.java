package com.langfun;

public class TestMethodDemo9 {

	public static void main(String[] args) {

      System.out.println(sum(10,20.5f,200.0));
      System.out.println(sum1(5,5));

	}


	static double sum(int a, float b, double c) {
		double sum=a+b+c;
		return sum;
	}

	static byte sum1(int i, int j) {
		byte c = (byte) (i+j);
		return c;
	}

}
