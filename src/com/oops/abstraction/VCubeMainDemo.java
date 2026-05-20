package com.oops.abstraction;

public class VCubeMainDemo {

	public static void main(String[] args) {

		VCubeAbs v1 = new DevOpsVCube();
		v1.method1();

		System.out.println("Devops related info***************");
		VCubeAbs d = new DevOpsVCube();
		d.dailyAssignment();
		d.technical();
		d.mockinterviews();

		System.out.println("java related info***************");
		VCubeAbs j = new JavaVcube();
		j.dailyAssignment();
		j.technical();
		j.mockinterviews();

		System.out.println("Python related info***************");
		VCubeAbs p = new PythonVcube();
		p.dailyAssignment();
		p.mockinterviews();

	}

}
