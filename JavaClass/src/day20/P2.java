package day20;

public class P2 {
	public static void main(String[] args) {
		String s = "2,5";

		try {
			int num = Integer.parseInt(s);
			System.out.println(num);
		} catch (NumberFormatException a) {

			System.out.println(a.getLocalizedMessage());
		}
		System.out.println("Executed");
	}
}