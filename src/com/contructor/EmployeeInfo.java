package com.contructor;

public class EmployeeInfo {
	int empId;
	String empName;

   //parameterized constructor
	EmployeeInfo(int empId, String empName){
		this.empId = empId;
		this.empName = empName;
		System.out.println("EmployeeInfo constructor executed");
	}

	void display(){
	   System.out.println("Employee ID:"+empId);
	   System.out.println("Employee Name:"+empName);

	}

	public static void main(String[] args) {
		EmployeeInfo e1 = new EmployeeInfo(101, "Rahul");
		EmployeeInfo e2 = new EmployeeInfo(102, "Sneha");

		e1.display();
		e2.display();
	}

}
