package com.exceptionalHandling2;

import java.io.File;

//IOException
public class TestExDemo10 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		File f = new File("c:\\Java code\\Demo\\mahesh2.word");
		try {
			f.createNewFile();
		} catch (Exception e) {
			System.out.println("in catch");
			e.printStackTrace();
		}
		System.out.println("Main method ended");
	}

}
