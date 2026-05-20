package com.fileiohandling;

import java.io.File;

public class TestFileDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started!!");
		File f = new File("C:\\Users\\edula");

		String[] istofFiles = f.list();
		int count = 0;
		for (String File : istofFiles) {
			System.out.println(File);
			count++;
		}

		System.out.println("Total count:" + count);

	}

}
