package day20;

public class P4 {
	public static void main(String[] args) {

		System.out.println("Main starts");
		String[] x = { "Javajyhh", null, "Kevin", "python" };
		try {
			char x1 = x[0].toUpperCase().charAt(9);
		} catch (ArrayIndexOutOfBoundsException b) {
			b.printStackTrace();
		} catch(StringIndexOutOfBoundsException b) {
			b.printStackTrace();
		} catch (NullPointerException b) {
			b.printStackTrace();
		} 
		
		System.out.println("Main ends");
	}
}