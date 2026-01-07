package Review;

import java.util.Arrays;
import java.util.stream.IntStream;

public class FirstMissingNumber {
	public static void main(String[] args) {
		int[] arr = { -3,-1,2, 2, 4, 7, 8 };

		int min = Arrays.stream(arr).min().orElseThrow(() -> new IllegalArgumentException("Array is empty"));
		int max = Arrays.stream(arr).max().orElseThrow(() -> new IllegalArgumentException("Array is empty"));
		
		int missing = IntStream.rangeClosed(min, max).filter(n-> Arrays.stream(arr).noneMatch(x-> x==n)).findFirst().orElse(0);
		System.out.println(missing);
		
		
		int missingP = IntStream.rangeClosed(min, max).filter(x->x>0).filter(n-> Arrays.stream(arr).noneMatch(x-> x==n)).findFirst().orElse(0);
		System.out.println(missingP);
	}

}