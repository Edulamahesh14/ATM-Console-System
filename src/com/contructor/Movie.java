package com.contructor;

public class Movie {
	String moviename;
	String moviedirector;
	String mhero;
	String mheroine;
	int mprice;

	Movie(){
		this(null);
		System.out.println("Welcome to Movie");
		System.out.println("No-arg constructor called!");
	}

	Movie(String i) {
		this(i, null);
      System.out.println("one-arg constructor called!");
	}

	Movie(String i, String j) {
		this(i, j, null);
	      System.out.println("two-arg constructor called!");
	}

	Movie(String i, String j, String k) {
		this(i, j, k, null);
	      System.out.println("three-arg constructor called!");
	}

	Movie(String i, String j, String k, String l) {
		this(i, j, k, l, 0);
	      System.out.println("four-arg constructor called!");

	}

	Movie(String i, String j, String k, String l, int n) {
		this.moviename = i;
		this.moviedirector = j;
		this.mhero = k;
		this.mheroine = l;
		this.mprice = n;
	      System.out.println("five-arg constructor called!");

	}

	public static void main(String[] args) {
		System.out.println("Main method called!");
		Movie m = new Movie();
		m.display();

		Movie m5 = new Movie("Arjun Reddy");
		m5.display();

		Movie m1 = new Movie("Arjun Reddy", "sandeep reddy");
		m1.display();

		Movie m2 = new Movie("Arjun Reddy", "sandeep reddy", "Vijay");
		m2.display();

		Movie m3 = new Movie("Arjun Reddy", "sandeep reddy", "Vijay", "preethi");
		m3.display();

		Movie m4 = new Movie("Arjun Reddy", "sandeep reddy", "Vijay", "preethi", 560);
		m4.display();

	}

	void display() {
		System.out.println("Movie Name:" + moviename);
		System.out.println("Movie Director:" + moviedirector);
		System.out.println("Movie Hero:" + mhero);
		System.out.println("Movie Heroine:" + mheroine);
		System.out.println("Movie Ticket price:" + mprice);
	}

}
