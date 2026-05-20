package com.atmproject;

public interface AtmInterface {
	void checkbalance();

	void Deposite(double deposited);

	void withdraw(double withdrawn);

	void changepinnumber(int a2, int b);
}
