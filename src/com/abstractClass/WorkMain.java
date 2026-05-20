package com.abstractClass;

public class WorkMain {

	public static void main(String[] args) {
		Workable w = new Developer(1, "Mahesh", 35000, "Java");

		w.displayEmployeeInfo();
		w.work();
		w.takeBreak();
		w.calculateBonus();

		System.out.println("**************************************");

		Workable w1 = new Manager(2, "Moahn", 45000, 5);
		w1.displayEmployeeInfo();
		w1.work();
		w1.takeBreak();
		w1.calculateBonus();

	}

}
