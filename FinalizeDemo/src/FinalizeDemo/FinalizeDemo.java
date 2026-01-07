package FinalizeDemo;

public class FinalizeDemo {
	public void finalize() {
		System.out.println("Collected");
	}
	public static void main(String [] a) {
		FinalizeDemo m=new FinalizeDemo();
		System.out.println(m.hashCode());
		FinalizeDemo m1=new FinalizeDemo();
		System.out.println(m1.hashCode());
		m=new FinalizeDemo();
		System.out.println(m.hashCode());
		System.gc();
		System.out.println(m.hashCode());
	}

}
