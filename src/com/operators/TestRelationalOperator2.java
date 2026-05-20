package com.operators;

public class TestRelationalOperator2 {

	public static void main(String[] args) {
      String s = "Mahesh";//(String literal)stored in SCP
      String s1 = "Mahesh";//stored in SCP
      System.out.println(s==s1);//SCP(String Constant Pool)check the address of the literals
      //true because both address are same SCP +SCP

      System.out.println(s.equals(s1));


      String s2 = "charan";//stored in SCP
      String s3 = new String("charan");//stored in Heap
      System.out.println(s2 == s3);//false because it checks address both address are different SCP+heap

      System.out.println(s2.equals(s3));

      int a=10;
      int b =10;
      System.out.println(a >> b);
      System.out.println(a << b);
	}

}
