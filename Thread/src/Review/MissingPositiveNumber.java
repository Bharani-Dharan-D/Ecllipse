package Review;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MissingPositiveNumber {
	public static void main(String[] args) {
		int[] arr = { 5, 1, -2, 4, 8, 5 };
		Set<Integer> a1 = Arrays.stream(arr).filter(x -> x > 0).boxed().collect(Collectors.toSet());

		Integer a2 = IntStream.iterate(1, y -> y + 1).filter(y -> !a1.contains(y)).findFirst().orElse(-1);
		System.out.println(a2);
	}
}