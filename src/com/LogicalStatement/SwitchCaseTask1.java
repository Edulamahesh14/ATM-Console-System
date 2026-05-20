package com.LogicalStatement;

import java.util.Scanner;

public class SwitchCaseTask1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn = "";

		do {
			System.out.println("Enter a value:");
			int a = sc.nextInt();

			System.out.println("Enter b value:");
			int b = sc.nextInt();

			System.out.println("Enter the symbol to proceed like + - * / % !!:");
			String symb = sc.next();

			switch (symb) {
			case "+":
				System.out.println("Addition of Two numbers:" + (a + b));
				break;

			case "-":
				System.out.println("Subtraction of Two numbers" + (a - b));
				break;

			case "*":
				System.out.println("Multiplication of Two numbers:" + (a * b));
				break;

			case "/":
				System.out.println("Division of Two numbers:" + (a / b));
				break;

			case "%":
				System.out.println("Modulus of Two numbers:" + (a % b));
				break;
			default:
				System.out.println("Invalid symbol");
				break;
			}

			System.out.println("Do you  want to continue Y or N:");
			yn = sc.next();
		} while (yn.equalsIgnoreCase("Y"));

	}

}
