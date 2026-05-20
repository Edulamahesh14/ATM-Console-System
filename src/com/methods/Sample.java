package com.methods;

public class Sample {

	{
	    System.out.println("Instance block executed");
	}
	public static void main(String[] args) {
       System.out.println("Main method executed");
       Sample s = new Sample();
       Sample s1 = new Sample();
	}

}
