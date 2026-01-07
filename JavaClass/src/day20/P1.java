package day20;

public class P1 {
	public static void main(String []args) {
	System.out.println("Main Starts");
	int a=10;
	int b=0;
	try {
	int c=a/b;
    System.out.println(c);
	}
	catch(ArithmeticException aq) {
//		aq.printStackTrace();
//		System.out.println(aq.getMessage());
		System.out.println(aq);
		
	}
	finally {
		System.out.println("Finally executes");
	}
	System.out.println("Main Ends");

}
}
