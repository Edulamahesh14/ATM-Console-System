package com.exceptionalHandling2;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestExDemo11 {

	public static void main(String[] args) {

//		int a = 65;
//		char a1 = 105;
//		
//		System.out.println((char) a);
//		System.out.println(a1);

		File f = new File("c:\\Java code\\Demo\\mahesh.txt");
		// The character read, or -1 if the end of the stream has been reached
		try {
			FileReader fr = new FileReader(f);
			int i = fr.read();

			while (i != -1) {
				System.out.print((char) i);
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				i = fr.read();
			}

		} catch (IOException f1) {
			f1.printStackTrace();
		}
	}

}
