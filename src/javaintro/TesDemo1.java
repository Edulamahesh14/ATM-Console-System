package javaintro;

public class TesDemo1 {

	int x=100;
	int y=20;

	public static void main(String[] args) {

		TesDemo1 t = new TesDemo1();
		System.out.println(t);

		TesDemo1 t1 = new TesDemo1();
		System.out.println(t1);

		TesDemo1 t2 = new TesDemo1();
		System.out.println(t2);

		t=null;
		System.gc();

		t1=t2;

		System.out.println(t);
		System.out.println(t1);
		System.out.println(t2);
	}
	@Override
	protected void finalize() {
		System.out.println("Finalized method called!");
	}

}
