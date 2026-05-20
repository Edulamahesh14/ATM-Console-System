package com.fileiohandling;

import java.io.File;
import java.io.IOException;

public class TestFileDemo2 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started!!");
		File f = new File("C:\\Users\\edula\\test\\Test4");

//		boolean status = f.createNewFile();
		f.mkdir();// creates file

		File f1 = new File(f, "mahesh");
		if (f1.exists()) {
			System.out.println("file existed");
		} else {
			f1.createNewFile();
		}

		System.out.println("AbsolutePath:" + f1.getAbsolutePath());
		System.out.println("CanonicalPath:" + f1.getCanonicalPath());
		System.out.println("Total space:" + f1.getTotalSpace());
		System.out.println("Free space:" + f1.getFreeSpace());

		f1.createNewFile();

		File f2 = new File("C:\\Users\\edula\\test\\Test3\\mahesh");
		f2.delete();

		System.out.println("main method ended!!");
	}

}
