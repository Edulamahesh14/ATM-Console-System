package com.exceptionalHandling2;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestExDemo14 {

	public static void main(String[] args) throws IOException, InterruptedException {
		File f = new File("c:\\Java code\\Demo\\mahesh.txt");
		FileReader fr = new FileReader(f);
		int i = fr.read();

		while (i != -1) {
			System.out.print((char) i);
			Thread.sleep(200);
			i = fr.read();
		}
	}
}
