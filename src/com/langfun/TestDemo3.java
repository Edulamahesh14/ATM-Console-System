package com.langfun;

public class TestDemo3 {

	//static object creation(static variable)
	 static TestDemo3 t1 = new TestDemo3();

	//static block
	  static {
		  System.out.println("static block1 called");
	  }
	  static {
		  System.out.println("static block2 called");
	  }


     //main method
	public static void main(String[] args) {
      System.out.println("Main method");


	}



	//instance block
	{
		System.out.println("Instance block1 called");
	}
	{
		System.out.println("Instance block2 called");
	}
}
