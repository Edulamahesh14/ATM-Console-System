//package com.langfun;
//
//public class TestDemo7 {
//
//	@Override
//	protected void finalize() throws Throwable {
//		System.out.println("finalize method called !!");
//	}
//	static TestDemo7 t = new TestDemo7();
//
//
//	static void hello() {
//		System.out.println("Hello Method Started");
//		TestDemo7 t11 =new TestDemo7();
//		System.out.println(t11);
//		System.out.println("Hello Method ended");
//	}
//	public static void main(String[] args) {
//		TestDemo7 t7 = new TestDemo7();
//		System.out.println(t7);
//		//address of the object @4517d9a3
//
//	TestDemo7 t8 = new TestDemo7();
//     System.out.println(t8);
//     //address of the object @372f7a8d
//
//     TestDemo7 t9 = new TestDemo7();
//     System.out.println(t9);
//     //address of the object @2f92e0f4
//     System.out.println(t);
//     //1.nullifying the object
//     t7= null;
//     TestDemo7 t10 = new TestDemo7();
//     //2.Re-assigning the object
//     t10 = t8;
//     System.out.println(t10);
//     //3.Anonymous object
//     new TestDemo7();
//
//     //4.method inside method
//     hello();
//
//System.out.println(t7);
//
//     System.gc();
//
//	}
//
//
//}
