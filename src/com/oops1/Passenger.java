package com.oops1;

public class Passenger {
	private int contact;
	private String name;
	private String email;
	private final String passportNo = "df4567";

	public int getContact() {
		return contact;
	}

	public void setContact(int contact) {
		this.contact = contact;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassportNo() {
		return passportNo;
	}

	public Passenger() {

	}

//	@Override
//	public String toString() {
//		return "Passenger [contact=" + contact + ", name=" + name + ", email=" + email + ", passportNo=" + passportNo
//				+ "]";
//	}
//	

	public Passenger(int contact, String name, String email) {
		super();
		this.contact = contact;
		this.name = name;
		this.email = email;
	}

	@Override
	public String toString() {
		return "Passenger [contact=" + contact + ", name=" + name + ", email=" + email + ", passportNo=" + passportNo
				+ "]";
	}

//	public Passenger(String passportNo) {
//		this.passportNo = passportNo;
//	}

}
