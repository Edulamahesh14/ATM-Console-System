package com.arrays;

public class TestArrDemo3 {

	public static void main(String[] args) {

		// creating an object
		TestArrDemo3 t2 = new TestArrDemo3();// address of the object com.arrays.TestArrDemo3@4517d9a3

		System.out.println(t2);

		// Declaring and creation
		int[] n = new int[8];// 2147483647 maximum size we can store here

		int[] n1 = new int[0];// atleast there should be zero otherwise there will be CTE
								// int[] n2 = new int[-7];// can't use negative words

		System.out.println(n);// address of the object [I@4517d9a3
		System.out.println(n1);// address of the object [I@372f7a8d

		// Initialization
		n[0] = 101;
		n[1] = 102;
		n[2] = 103;
		n[3] = 104;
		n[4] = 105;
		n[5] = 106;
		int len = n.length;
		System.out.println(len);// finding the length of the variable

		// represent
		for (int i = 0; i < len; i++) {
//			System.out.print(i + " "); print index position 0 1 2 3 4 5
			System.out.print(n[i] + " ");// print values inside the index
		}

	}

}
