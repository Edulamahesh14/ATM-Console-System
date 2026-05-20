package com.oopsTask;

public class InheritanceTask {

	public static void main(String[] args) {

		Laptop l = new Laptop(6000, "Dell");
		l.ShowDetails();
		l.Openlid();

		Smartphone s = new Smartphone(8000, "galaxy");
		s.ShowDetails();
		s.makeacall();
	}

}
