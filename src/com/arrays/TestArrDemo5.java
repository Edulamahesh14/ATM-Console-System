package com.arrays;

public class TestArrDemo5 {

	public static void main(String[] args) {
		String[] name = new String[5];

		name[0] = "mahesh";
		name[1] = "suresh";
		name[2] = "koushik";
		name[3] = "Varma";
		name[4] = "charan";

		for (String element : name) {
			System.out.println(element);
		}

		System.out.println("*************************");

		float[] height = new float[3];

		height[0] = (float) 7.4;
		height[1] = (float) 8.4;
		height[2] = (float) 4.8;

		for (float element : height) {
			System.out.println(element);
		}
	}

}
//package com.arrays;
//
//public class TestArrDemo5 {
//
//    public static void main(String[] args) {
//
//        String[] name = {"mahesh","suresh","koushik","Varma","charan"};
//
//        for (int i = 0; i < name.length; i++) {
//            System.out.println(name[i]);
//        }
//
//        System.out.println("*************************");
//
//        float[] height = {7.4f, 8.4f, 4.8f};
//
//        for (int i = 0; i < height.length; i++) {
//            System.out.println(height[i]);
//        }
//    }
//}
