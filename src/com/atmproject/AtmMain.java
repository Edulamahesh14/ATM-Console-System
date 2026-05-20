package com.atmproject;

import java.util.Scanner;

public class AtmMain {

	public static void main(String[] args) {
		Atm atm = new Atm(3500, 3322, 123456);

		AtmOperationImp imp = new AtmOperationImp(atm);

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the ATmAccount Number:");
		int Atmacc1 = sc.nextInt();
		System.out.println("Enter the ATmPIN Number:");
		int Atmpin1 = sc.nextInt();

		if (atm.getPin() == Atmpin1 && atm.getAccountno() == Atmacc1) {
			while (true) {
				System.out.println("Welcome to MSP Banking!!");

				System.out.println("1.ViewBalance\n" + "2.Withdraw Amount\n" + "3.Deposite Amount\n"
						+ "4.Pin Generation\n" + "5.Exit\n");
				System.out.println("Enter the choice:");
				int ch = sc.nextInt();

				switch (ch) {
				case 1:
					imp.checkbalance();
					break;

				case 2:
					System.out.println("Enter the amount to be withdrawn:");
					double withdrawn = sc.nextDouble();
					imp.withdraw(withdrawn);
					break;

				case 3:
					System.out.println("Enter the amount to Deposite:");
					double deposited = sc.nextDouble();
					imp.Deposite(deposited);
					break;

				case 4:
					System.out.println("Enter the Current Pin:");
					int a = sc.nextInt();
					System.out.println("Enter NewPIN:");
					int b = sc.nextInt();
					imp.changepinnumber(a, b);
					break;

				case 5:
					System.out.println("Thankyou for Reaching us MSP Banking");
					System.exit(0);

				default:
					System.out.println("Invalid choice");

				}
				if (ch == 5) {
					break;
				}
			}

		} else {
			System.out.println("Invalid Accountno or pin");
		}
	}
}
