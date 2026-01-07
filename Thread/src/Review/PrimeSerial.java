package Review;

import java.util.List;
import java.util.stream.IntStream;

public class PrimeSerial {

	public static void main(String[] args) {
		int num = 110;
		List<Integer> primes = generatePrimes(num);
		System.out.println("Prime numbers up to " + num + ": " + primes);
	}

	public static List<Integer> generatePrimes(int n) {
		return IntStream.rangeClosed(1, n)
				.filter(x -> IntStream.rangeClosed(2, (int) Math.sqrt(x)).allMatch(y -> x % y != 0)).boxed().toList();
	}

}
