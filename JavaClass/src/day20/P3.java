package day20;

public class P3 {
	public static void main(String []args) {
		System.out.println("Program Started");
		String s=null;
		try {
		System.out.println(s.toUpperCase());
		}
		catch(NullPointerException a) {
		System.out.println(a.getMessage());
		}
	}

}
