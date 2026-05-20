package com.stringhandling;

public class TestStrDemo20 {

	public static void main(String[] args) {
		StringBuffer sb1 = new StringBuffer();
		System.out.println(sb1.length());// 0
		System.out.println(sb1.capacity());// 16

		System.out.println(sb1);// space not address of the object referenece
		System.out.println("hello");

		StringBuffer sb2 = new StringBuffer("java");
		System.out.println(sb2.length());// 4
		System.out.println(sb2.capacity());// 20

		StringBuffer sb3 = new StringBuffer();// sb3<16=16 sb3<=34=34 sb3<=70=70
		sb3.append("Srikanthhsshchkdsbcksdbckbkdcbdkbckdbckdbcwdwlbcwjbkjewbkjwbkewvkewbvebvebv");
		System.out.println(sb3.capacity()); // (old capacity*2)+2 =16*2+2=34
	}

}
