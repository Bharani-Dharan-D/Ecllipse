package day20;

public class Customer {
	public static void main(String[] args) throws CibilScoreException {
		int cs = 369;
		if (cs > 800)
			System.out.println("Good to go");
		else if (cs > 600)
			System.out.println("Fair");
		else if (cs > 400)
			System.out.println("Average");
		else {
			try {
				throw new CibilScoreException("Not Eligible");
			} catch (CibilScoreException a) {
				System.out.println("Not Eligible for Loan");
			}
		}
	}
}
