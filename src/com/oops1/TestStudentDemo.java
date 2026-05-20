package com.oops1;

public class TestStudentDemo {
	public static void main(String[] args) {
		System.out.println("Main method started");

		// Create object of Student class
		// when the data is private, we cannot access the data outside of the classes.
		Student t1 = new Student();

		t1.setStno(10);
		System.out.println(t1.getStno());

		t1.setStname("Mahesh");
		System.out.println(t1.getStname());

		t1.setSage(26);
		System.out.println(t1.getSage());

//		t1.stno = 11;
//		t1.stname = "mahesh"; 
//		t1.age = 26;

		// accessing data from one class to another class
//		System.out.println(t1.stno);
//		System.out.println(t1.stname);
//		System.out.println(t1.age);

		Employee e = new Employee();
		// setter and getter

		e.setempId(95);
		System.out.println(e.getempId());

		e.setempName("krish");
		System.out.println(e.getempName());

		e.setsalary(56000);
		System.out.println(e.getsalary());

//		e.empId = 101;
//		e.empName = "suresh";
//		e.salary = 45000;

//		System.out.println(e.empId);
//		System.out.println(e.empName);
//		System.out.println(e.salary);

	}

}
