package com.langfun;

class Address{
	int flatno = 1001;
	String colony = "KPHB";
	String city = "hyderabad";
	long pin = 5000169;

}
public class Employee {
     int eid=1;
     String ename="Address bar";
     Address address = new Address();

	public static void main(String[] args) {
		Employee e = new Employee();
		System.out.println(e.eid);//0
		System.out.println(e.ename);//null
		System.out.println(e.address.pin);
	}

}
