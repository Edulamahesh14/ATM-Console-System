package com.fileiohandling;

import java.io.FileReader;
import java.io.IOException;

public class TestFileDemo4 {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("main method started!!");
		FileReader f = new FileReader("C:\\Users\\edula\\test\\Test4\\mahesh.txt");

		int i = f.read();

		while (i != -1) {
			System.out.println((char) i);
			Thread.sleep(500);
			i = f.read();
		}

	}

}
