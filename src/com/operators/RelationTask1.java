package com.operators;

public class RelationTask1 {

	public static void main(String[] args) {
		byte a = 12;
		byte b = 12;

		short p = 32767;
		short q = 32767;

        int c = 234567;
        int d = 234567;

        long r = 994918208;
        long s = 994918208;

        float f = 10.54545454f;
        float f1 = 10.54545454f;

        double d1 = 10.28291003874d;
        double d2 = 10.28291003874d;

        double x = 0.1 + 0.2;
        double y = 0.3;

        char c1 = 'A';
        char c2 = 66;

        System.out.println(x == y);
        System.out.println(y);


		System.out.println("Relational opertor with Byte");
		System.out.println(a==b);
		System.out.println(a!=b);
		System.out.println(a<b);
		System.out.println(a>b);
		System.out.println(a<=b);
		System.out.println(a>=b);


		System.out.println("Relational opertor with Short");
		System.out.println(p==q);
		System.out.println(p!=q);
		System.out.println(p<q);
		System.out.println(p>q);
		System.out.println(p<=q);
		System.out.println(p>=q);


		System.out.println("Relational opertor with int");
		System.out.println(c==d);
		System.out.println(c!=d);
		System.out.println(c<d);
		System.out.println(c>d);
		System.out.println(c<=d);
		System.out.println(c>=d);

		System.out.println("Relational opertor with long");
		System.out.println(r==s);
		System.out.println(r!=s);
		System.out.println(r<s);
		System.out.println(r>s);
		System.out.println(r<=s);
		System.out.println(r>=s);


		System.out.println("Relational opertor with float");
		System.out.println(f==f1);
		System.out.println(f!=f1);
		System.out.println(f<f1);
		System.out.println(f>f1);
		System.out.println(f<=f1);
		System.out.println(f>=f1);

		System.out.println("Relational opertor with double");
		System.out.println(d1==d2);
		System.out.println(d1!=d2);
		System.out.println(d1<d2);
		System.out.println(d1>d2);
		System.out.println(d1<=d2);
		System.out.println(d1>=d2);

		System.out.println("Relational opertor with char");
		System.out.println(c1==c2);
		System.out.println(c1!=c2);
		System.out.println(c1<c2);
		System.out.println(c1>c2);
		System.out.println(c1<=c2);
		System.out.println(c1>=c2);
	}

}
