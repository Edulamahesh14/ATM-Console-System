package com.abstractClass;

public interface Workable {
	abstract void work();

	default void takeBreak() {
		System.out.println("takebreak brother");
	}

	abstract void displayEmployeeInfo();

	abstract double calculateBonus();
}
