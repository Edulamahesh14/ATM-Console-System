package com.langfun;

public class TestDemo4 {

	public static void main(String[] args) {
      System.out.println("main method started");
      System.out.println(Thread.currentThread());
      //instance method
      TestDemo4 t = new TestDemo4();
      t.hello();

      //static method
      show();

      System.out.println("main method ended");
	}

	public static void show() {
		System.out.println("static method");
		System.out.println(Thread.currentThread());

	}

	public void hello() {
		System.out.println("instance method");
		System.out.println(Thread.currentThread());//main thread present in the execution
	}

}
//all this happened in stack area
