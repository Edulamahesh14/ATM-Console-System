package com.langfun;
import java.util.Scanner;


public class TestMethodDemo6 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
     System.out.println("main method started:");
     TestMethodDemo6 t = new TestMethodDemo6();
//     int age=t.getEmpAge();
//     String name=t.getEmpName();
     double sal=t.getEmpSalary();
     double bonus =t.getEmpBonus();

     System.out.println("Employee age:"+t.getEmpAge());
     System.out.println("Employee name:"+t.getEmpName());
     System.out.println("Employee Bonus:"+sal);
     System.out.println("Employee salary:"+bonus);

	}

	int getEmpAge(){
		System.out.println("Enter emp age:");
		int age = sc.nextInt();
		return age;
	}
	String getEmpName() {
		sc.nextLine();
		System.out.println("Enter Emp name:");
		String name = sc.nextLine();
		return name;

	}
	double getEmpBonus() {
		System.out.println("Enter Emp Bonus:");
		double bonus = sc.nextDouble();
		return bonus;
	}
	double getEmpSalary() {
		System.out.println("Enter Emp salary:");
		double sal = sc.nextDouble();
		return sal;
	}
	double getEmpcomany() {
		System.out.println("Enter Emp salary:");
		double sal = sc.nextDouble();
		return sal;
	}

}
