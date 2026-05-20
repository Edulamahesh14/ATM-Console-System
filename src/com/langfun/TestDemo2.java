package com.langfun;

public class TestDemo2 {

	public static void main(String[] args) throws ClassNotFoundException{
		System.out.println("Main Method Started from TestDemo2");

//		Class.forName("com.langfun.TestIdentifiersDemo1");

		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Class loaded Successfully");
	}

}
