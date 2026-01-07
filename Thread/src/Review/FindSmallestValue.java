package Review;

import java.util.Arrays;
import java.util.List;

public class FindSmallestValue {
	public static int findValue(int[] arr) {
		int sum = 0;
		int pre = 0;
		int min = Integer.MAX_VALUE;

		for (int num : arr) {
			sum += num;
			int result = sum - pre;
			min = Math.min(min, num);
			pre = sum;	

		}
		return min;
	}

	public static void main(String[] args) {
		int[] arr = { 6, 4, 9, 3 };
		System.out.println("Smallest Value = " + findValue(arr));

		List<Integer> a = Arrays.asList(1, 2, 3);
		List<Integer> b = Arrays.asList(4, 5, 6);
		List<List<Integer>> c = Arrays.asList(a, b);
		List<Integer> d = c.stream().flatMap(x-> x.stream()).toList();
		System.out.println(d);
	}
}
