package javaintro;

public class TestDataTypes {

	byte b =(byte)257;
	short s = (short)32768;
	int i = 2147483647;
	long l=2147483648L;

	float f = 34.23456789675F;
	float f1=10f;
	double d = 34.1234567891234567d;

	char c;
	boolean bo;
  //JVM will provide default values for primitive data types as mentioned
	public static void main(String[] args) {
		TestDataTypes t = new TestDataTypes();
		//default values of the primitive
		System.out.println(t.b);//0
		System.out.println(t.s);//0
		System.out.println(t.i);//0
		System.out.println(t.l);//0

		System.out.println(t.f);//0.0
		System.out.println(t.f1);//0.0
		System.out.println(t.d);//0.

		System.out.println(t.c);//space" "
		System.out.println(t.bo);//false






	}

}
