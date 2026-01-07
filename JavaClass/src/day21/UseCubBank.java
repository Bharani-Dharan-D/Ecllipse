package day21;

public class UseCubBank {
	public static void main(String[] args) {
		CubBank cb = new CubBank();
		System.out.println(cb.rateOfInterest(1000));
		System.out.println(cb.branch());
		System.out.println(Bank.accNumber(1433356655933L));
	}

}

interface Bank {
	public int rateOfInterest(int a);
	public static long accNumber(long a) {
		return a;
	}
	public default String branch() {
		return "Perungudi";
	}
}
class CubBank implements Bank {
	public int rateOfInterest(int x) {
		return x * 5 / 100;
	}
//	public String branch() {
//		return "Kandanchavadi";
//	}

}