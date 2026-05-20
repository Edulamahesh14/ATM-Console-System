package com.fileiohandling;

import java.io.FileWriter;
import java.io.IOException;

public class TestDemo5 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started!!");
		FileWriter f = new FileWriter("C:\\Users\\edula\\test\\Test4\\mahesh.txt");

		char[] ch = { 'A', 'P', 'P' };

		f.write(ch);
		f.write(45);
		f.write(65);
		f.write(66);
		f.write(67);
		f.write(68);
		f.write('\n');
		f.write("String can also store in filewiter");
		f.flush();
		System.out.println("main method ended!!");

	}

}
