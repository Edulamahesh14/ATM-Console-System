package com.contructor;

public class Cricket {
    int jerseyNo;
    String pname;

    Cricket(){
    	System.out.println("no-arg constructor");
    	System.out.println("Welcome Java!");

    }
    Cricket(int i, String s){
    	this();//calling no-arg constructor inside the parameterized constructor
    	this.jerseyNo=i;
    	this.pname=s;
    	System.out.println("Parametarized constructor");

    }
	public static void main(String[] args) {
		System.out.println("Main method started");
		Cricket c = new Cricket(45,"Rohith");
		c.display();

		Cricket c1 = new Cricket(1,"Abhishek");
		c1.display();

	}

	void display(){
		System.out.println("Cricketer JerseyNo:"+jerseyNo);
		System.out.println("Cricketer Player name:"+pname);

	}

}
