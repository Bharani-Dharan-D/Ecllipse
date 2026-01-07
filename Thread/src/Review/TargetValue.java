package Review;

import java.util.List;
import java.util.stream.IntStream;

public class TargetValue {
	public static void main(String[] args) {

		int[] arr = { 2, 4, 3, 7, 5, 8, 1, 6 };
		int target = 9;
		List<String> a = IntStream
				.range(0, arr.length).boxed().flatMap(i -> IntStream.range(i + 1, arr.length)
						.filter(j -> arr[i] + arr[j] == target).mapToObj(j -> "(" + arr[i] + "," + arr[j] + ")"))
				.toList();
		System.out.println("paris matching " + target + ":" + a);

		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] + arr[j] == target) {
					System.out.println("(" + arr[i] + "," + arr[j] + ")");
				}
			}
		}
	}
}