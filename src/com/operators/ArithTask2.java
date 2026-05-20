package com.operators;

public class ArithTask2 {

	public static void main(String[] args) {
      String s = "Mahesh";//stores in SCP
      String s1 = "Mahesh";//stores in SCP

      String a = new String("Mohan");//stores in Heap
      String a1 = "Mohan";//stores in SCP



      System.out.println(s==s1);//check the address of the variables
      System.out.println(a==a1);//check the address of the variables
      System.out.println(s.equals(s1));//checks the variables are same or not
      System.out.println(s.equals(s1));//checks the variables are same or not

	}
}
