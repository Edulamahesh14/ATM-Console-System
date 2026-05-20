package com.labtasks;

public class Task11 {
	String sname;
	int id;

	Task11() {
		System.out.println("no-arg constructor");
	}

	Task11(String sname, int id) {
		this.sname = sname;
		this.id = id;
		System.out.println("parameterized constructor");
	}

	public static void main(String[] args) {
		Task11 t = new Task11("mahesh", 101);
		Task11 t1 = new Task11();

		System.out.println("main method called!!");
		System.out.println(t.sname);
		System.out.println(t.id);
	}

}
