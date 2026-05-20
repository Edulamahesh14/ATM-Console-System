package javaintro;

public class Employee {

	//instance variable
	int eid;
	String ename;

	//instance block
	{
		System.out.println("Hi I'm Instance block");
	}

	//instance method
	void instance() {
		System.out.println("Hi I'm Instance method");
	}


	//static variable
	static String EmplyoeeCompany;
	static int EmpRegNo;

	//static block
	static {
		System.out.println("Hii I'm static block");
	}
	//static method
	static void Salary(){
		System.out.println("Hii I'm static method");
	}

	public static void main(String[] args) {

		System.out.println("**********Object-1**************");
		Employee e1 = new Employee();
		e1.eid=1;
		e1.ename="Mahesh";
		System.out.println(e1.eid);
		System.out.println(e1.ename);
		e1.eid=2;
		System.out.println(e1.eid);

		//calling instance method
		e1.instance();

		//calling static method
		Employee.Salary();

		System.out.println("**********Object-2**************");
		Employee e2 = new Employee();

		System.out.println(e2.eid);
		System.out.println(e2.ename);

		EmplyoeeCompany="Infosys";
		EmpRegNo=1001;
		System.out.println(EmplyoeeCompany);
		System.out.println(EmpRegNo);


	}

}
