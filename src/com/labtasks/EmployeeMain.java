package com.labtasks;

public class EmployeeMain {

	public static void main(String[] args) {
		Developer d = new Developer("Mahesh", 34000);
		System.out.println("Developer Bonus:" + d.calculateBonus());

		Manager m = new Manager("koushik", 45000);
		System.out.println("Manager Bonus:" + m.calculateBonus());
	}

}
