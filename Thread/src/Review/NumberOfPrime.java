package Review;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class NumberOfPrime {
	public static void main(String[] args) {
		// normal primes
		int num = 17;
		boolean prime = IntStream.range(2, num).allMatch(x -> num % x != 0);
		System.out.println(num + (prime ? " is a Prime Number" : " is not a prime Number"));
//
//		// primes series
		int a = 23;
		List<Integer> primes = IntStream.rangeClosed(1, a).filter(x -> IntStream.range(2, x).allMatch(y -> x % y != 0))
				.boxed().collect(Collectors.toList());
		System.out.println(primes);
	    }
}