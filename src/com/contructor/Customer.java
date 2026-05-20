package com.contructor;

public class Customer {
	int cid;
	String cname;
	int csalary;

	//no-arg constructor
	Customer(){
		this(100,"suresh",20);//calling parameterized constructor
	  System.out.println("no-arg constructer called");
	}

	//parameterized constructor
	Customer(int id, String name,int salary){
		this.cid=id;
		this.cname=name;
		this.csalary= salary;
      System.out.println("Parameterized constructer called");
	}

	public static void main(String[] args) {
	System.out.println("Main method called!");
	Customer c = new Customer();
	Customer c1 = new Customer(11,"mahesh",45000);
	Customer c2 = new Customer();

	c.show();
	c1.show();
	c2.show();
	}

	//instance method
	void show() {
		System.out.println("Customer Id:"+cid);
		System.out.println("Customer name:"+cname);
		System.out.println("Customer salary:"+csalary);
	}



}
