package com.contructor;

public class Book {
	String title;
	int price;

	Book(String title, int price){
		this.title=title;
		this.price=price;
		System.out.println("Parameterized constructor");
	}

	Book(Book b){
		this.title = b.title;
		this.price = b.price;
		System.out.println("Copy constructor");
	}


	public static void main(String[] args) {
		Book b1 = new Book("Java", 500);
		Book b2 = new Book(b1);

		System.out.println(b1.title + " " + b1.price);
		System.out.println(b2.title + " " + b2.price);

	}

}
