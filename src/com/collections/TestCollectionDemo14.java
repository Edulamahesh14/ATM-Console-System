package com.collections;

import java.util.Stack;

public class TestCollectionDemo14 {

	public static void main(String[] args) {
		Stack<String> s = new Stack<>();
//		s.push("J2EE");
//		s.push("JSEE");
//		s.push("Html");
//		s.push("CSS");
//		s.push("JS");
//		s.push("Spring");
//		s.push("Spingboot");
// 
//		System.out.println(s.pop());// remove the top of the stack and return that object

//		System.out.println(s.peek());// return top of the stack

		System.out.println(s.search("CSS"));// return the 1 index from top of the stack
		System.out.println(s.empty());// tests it this stack is empty boolean->true,false
		System.out.println(s);
	}

}
