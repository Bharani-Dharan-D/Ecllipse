package day20;

public class VoteEligible {
	public static void main(String[] args) throws AgeException {
		try {
			int age = 17;

			if (age > 18) {
//				age = age / 0;
				System.out.println("Eligible to vote");
			} else {
				throw new AgeException("Invalid");

			}
		} catch (AgeException a) {

			System.out.println("Invalid Age");
		}
		System.out.println("Good to go");
	}

}
