package javaintro;

public class DataMembers {
	//instance variable
     int jno;
     String jname;

     //static variable
     static int CountryId;
     static String CountryName;

	public static void main(String[] args) {


		DataMembers.CountryId =91;
		DataMembers.CountryName = "india";
        //Access the data
		System.out.println("***1st object***");


	DataMembers t = new DataMembers();
	t.jname="MS Dhoni";
	t.jno = 15;
	System.out.println("Country ID: " + CountryId );
	System.out.println("Country Name: " + CountryName);
	System.out.println("J No:"+ t.jno);
	System.out.println("Name of the cricketer:"+ t.jname);


		System.out.println("***2nd object***");

		DataMembers c1 = new DataMembers();
		c1.jno = 18;
		c1.jname = "Virat Kohli";


		System.out.println("Country ID: " + CountryId );
		System.out.println("Country Name: " + CountryName);
		System.out.println("J No:"+ c1.jno);
		System.out.println("Name of the cricketer:"+ c1.jname);


		System.out.println("***3rd object***");
		DataMembers c2 = new DataMembers();
	    c2.jno=44;
	    c2.jname="Polard";

	    System.out.println("Country ID: " + CountryId );
		System.out.println("Country Name: " + CountryName);
		System.out.println("J No:"+ c2.jno);
		System.out.println("Name of the cricketer:"+ c2.jname);

		System.out.println("****4th Object*****");
		DataMembers c3 = new DataMembers();
		c3.jno = 45;
		c3.jname = "Rohith Sharma";

		System.out.println("Country ID:" + CountryId);
		System.out.println("Country Name:" + CountryName);
		System.out.println("J No:" + c3.jno);
		System.out.println("Jname:" + c3.jname);


		System.out.println("****5th Object*****");
		DataMembers c4 = new DataMembers();
		c4.jno = 45;
		c4.jname = "Rohith Sharma";

		System.out.println("Country ID:" + CountryId);
		System.out.println("Country Name:" + CountryName);
		System.out.println("J No:" + c4.jno);
		System.out.println("Jname:" + c4.jname);

		}



}
