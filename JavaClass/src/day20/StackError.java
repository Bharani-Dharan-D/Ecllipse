package day20;

public class StackError {
	public static void main(String []args) {
	StackError s=new StackError();
	s.get();
	}

	private void get() {
		System.out.println("Hello");
		get();
		System.out.println("Hi");
		
	}


}
