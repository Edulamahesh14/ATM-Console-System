package com.oops1;

public class TestPassengerDemo {

	public static void main(String[] args) {
		Passenger p = new Passenger();
		Passenger p1 = new Passenger();
//		Passenger p2 = new Passenger("ABC4528");

		p.setContact(998979868);
		p1.setContact(767587869);
		System.out.println(p.getContact());
		System.out.println(p1.getContact());
//
		p.setName("Srikanth");
//		p1.setName("mahesh");
		System.out.println(p.getName());
//		System.out.println(p1.getName());
//
		p.setEmail("allumahesh@gmail.com");
//		p1.setEmail("allumahesh1431@gmail.com");
		System.out.println(p.getEmail());
//		System.out.println(p1.getEmail());

//		System.out.println(p.getPassportNo());
		System.out.println(p.getPassportNo());

	}

}
