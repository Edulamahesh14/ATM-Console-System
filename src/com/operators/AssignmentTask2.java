package com.operators;

public class AssignmentTask2 {

	public static void main(String[] args) {
		//Task-1
//       int a = 20;
//       int b = 20;
//        b = a;
//        System.out.println(a);
//        System.out.println(b);

		//Task-2
		byte x =5;
//		x = x+10;->compilation error
		x+= 10;
		System.out.println(x);

		//Task-3
		short s = 100;
		s += 25.5;
		System.out.println(s);

		//Task-4
		int num = 50;
		num += 10;
		num -= 5;
        num *= 2;
	    num /= 5;
        num %= 6;
        System.out.println(num);

        //Task-5
        byte b = 10;
        b += 130;
        System.out.println(b);
	}

}
