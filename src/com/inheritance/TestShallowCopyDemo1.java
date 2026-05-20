package com.inheritance;

class Student implements Cloneable {
	int sid;
	String sname;

	Address address;

	public Student(int sid, String sname, Address address) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.address = address;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

}

class Address {
	String city;

	public Address(String city) {
		super();
		this.city = city;
	}

}

public class TestShallowCopyDemo1 {

	public static void main(String[] args) throws CloneNotSupportedException {
		System.out.println("main method started!");
		Address address = new Address("Hyderbad");
		Student s = new Student(101, "mahesh", address);
		Student s1 = (Student) s.clone();
		System.out.println(s.sid);
		System.out.println(s.sname);
		System.out.println(s.address.city);
		System.out.println(s);
		System.out.println("********************");
		System.out.println(s1.sid);
		System.out.println(s1.sname);
		System.out.println(s1.address.city);
		s1.sid = 103;
		System.out.println(s.sid);
		System.out.println(s1.sid);
		System.out.println("------------------------------");
		s1.address.city = "Bangalore";
		System.out.println(s.address.city);// bangalore
		System.out.println(s1.address.city);// bangalore
	}

}
