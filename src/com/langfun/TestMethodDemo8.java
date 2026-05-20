package com.langfun;

public class TestMethodDemo8 {

	public static void main(String[] args) {
       System.out.println("main method started:");
       int a =show('S');
       System.out.println(a);

       char c1 = show1(65);
    	System.out.println(c1);
	}
	//integer to char conversion need a explicit type casting
	static char show1(int a) {
		return (char) a;
	}
	//character can convert to integer using implicit type casting
	static int show(char k) {
		int a=k;
		return a;
	}

}
