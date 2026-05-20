package com.fileiohandling;

import java.io.File;
import java.io.IOException;

public class TestFileDemo1 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started!!");
		File f = new File("C:\\Users\\edula\\test\\Test1.txt");
		boolean status = f.createNewFile();

		if (status) {
			System.out.println("file has been created successfully!");
		} else {
			System.out.println("Something went wrong!");
		}
		System.out.println("main method ended!");
	}
}
