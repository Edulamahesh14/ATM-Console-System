package com.contructor;

public class Employee1 {
    String name;
    String destination;

    public static void main(String[] args) {
		System.out.println("main method from Employee!");
	}

    Employee1(String name, String destination){
    	this.name =name;
    	this.destination =destination;
    }
}

class Manager extends Employee1{
	double salary;

	//parameterized constructor
	public Manager(String name, double salary) {
		super(name,"Manager");
		this.salary= salary;
	}

     public static void main(String[] args) {
		System.out.println("main method from Manager!!");
		Manager m = new Manager("mahesh",34000.00);
		m.display();
	}
     void display(){
    	 System.out.println(name);
 		System.out.println(salary);
     }
}
