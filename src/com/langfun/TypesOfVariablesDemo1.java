package com.langfun;

public class TypesOfVariablesDemo1 {
    static int id=111;
    static String name="Vcube";
    int eid=12;
    String ename="mahesh";
	public static void main(String[] args) {
		int id=121;
		String name="VSS";

		TypesOfVariablesDemo1 t = new TypesOfVariablesDemo1();

		System.out.println(id);
		System.out.println(name);
		System.out.println(TypesOfVariablesDemo1.id);
		System.out.println(TypesOfVariablesDemo1.name);
		System.out.println(t.eid);
		System.out.println(t.ename);
	}

}
