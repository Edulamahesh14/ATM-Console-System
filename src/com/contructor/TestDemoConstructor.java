package com.contructor;

public class TestDemoConstructor {
    //if we don't write any constructor then the default constructor will call by compiler

	//declaring the values
	int pid;
	String pname;
	double price;

	//no-arg constructor
		TestDemoConstructor(){
			System.out.println("Hello no-arg constructor");
	}

	//parameterized constructor
	TestDemoConstructor(int pid, String pname, double price){
		System.out.println("Hello parameterized constructor");
		this.pid = pid;
		this.pname =  pname;
		this.price = price;
	}

	public static void main(String[] args) {
	    System.out.println("main method started!");

	    //creating object with the help of parameterized constructor
	    //passing the values while creating an object
	    TestDemoConstructor t1 = new TestDemoConstructor(122, "one node", 340000.0);

	    //Accessing the instance data
	    System.out.println(t1.pid);
	    System.out.println(t1.pname);
	    System.out.println(t1.price);


	    //creating object with the help of no-arg constructor
	    //creating object with the help of default constructor
	    TestDemoConstructor t= new TestDemoConstructor();

	    t.pid = 101;
	    t.pname = "iphone";
	    t.price = 100000;
	    System.out.println(t.pid);
	    System.out.println(t.pname);
	    System.out.println(t.price);
	}

}
