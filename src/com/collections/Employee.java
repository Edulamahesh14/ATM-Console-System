package com.collections;

public class Employee implements Comparable<Employee> {
	private int eid;
	private String ename;
	private double esal;
	private int age;
	private long phone;

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", esal=" + esal + ", age=" + age + ", phone=" + phone
				+ "]";
	}

	public Employee(int eid, String ename, double esal, int age, long phone) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.esal = esal;
		this.age = age;
		this.phone = phone;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public double getEsal() {
		return esal;
	}

	public void setEsal(double esal) {
		this.esal = esal;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	@Override
	public int compareTo(Employee o) {

		// First compare age
		if (this.age != o.age) {
			return Integer.compare(this.age, o.age);
		}

		// If age is same, compare name
		return this.ename.compareTo(o.ename);
	}

}
