package com.stringhandling;

public class TestStrDemo21 {

	public static void main(String[] args) {

		StringBuffer sb6 = new StringBuffer();
		sb6.ensureCapacity(50);
		sb6.append("srikanthhjsvqv  qyiwvqwyivqwicv");
		sb6.reverse();
		System.out.println(sb6);
		System.out.println(sb6.capacity());

		String s5 = "srikanth";
		StringBuffer sb5 = new StringBuffer(s5);
		System.out.println(sb5.delete(0, 3));

		StringBuffer sb4 = new StringBuffer("Srikanthjava");
		System.out.println(sb4.delete(0, 6));

		StringBuffer sb3 = new StringBuffer("srikanth");
		System.out.println(sb3);
		System.out.println(sb3.length());
		System.out.println(sb3.capacity());

		sb3.append("srikanthjavaavcubehajd");
		System.out.println(sb3.capacity());

		String s1 = new String("Sachin");
		String s2 = new String("Tendulkar");
		s1 = s1.concat(s2);
		System.out.println(s1);

		StringBuffer sb1 = new StringBuffer("Rishab");
		StringBuffer sb2 = new StringBuffer("Pant");
		sb1.append(sb2);
		System.out.println(sb1);

	}

}
