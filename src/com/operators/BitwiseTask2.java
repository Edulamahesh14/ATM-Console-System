package com.operators;

public class BitwiseTask2 {

	public static void main(String[] args) {
		int num = 29;   // 11101
		int position = 3; // bit position (0-based from right)

        if((num&1)==0)		{
        	System.out.println("Even Number");
        }else {
        	System.out.println("odd Number");
        }
	}

}
