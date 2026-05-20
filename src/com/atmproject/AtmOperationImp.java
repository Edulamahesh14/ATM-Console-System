package com.atmproject;

public class AtmOperationImp implements AtmInterface {

	Atm atm;

	// constructor
	public AtmOperationImp(Atm atm) {
		this.atm = atm;
	}

	public void checkbalance() {
		System.out.println("Available balance:" + atm.getBalance());
	}

	public void withdraw(double withdrawn) {
		if (withdrawn <= atm.getBalance()) {
			System.out.println("Collect cash:" + withdrawn);
			atm.setBalance(atm.getBalance() - withdrawn);
			checkbalance();
		} else {
			System.out.println("Insufficient Balance");
		}
	}

	public void Deposite(double deposited) {
		if (deposited >= 0) {
			System.out.println("Deposited Successfully!" + deposited);
			atm.setBalance(atm.getBalance() + deposited);
			checkbalance();
		}
	}

	public void changepinnumber(int a1, int b1) {
		if (atm.getPin() == b1) {
			System.out.println("Please Generate new Pin Both are similar!!");
		} else {
			System.out.println("Your Pin generated Successully" + b1);
			atm.setPin(b1);

		}
	}

}
