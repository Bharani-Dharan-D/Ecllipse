package Review;

import java.time.Instant;
import java.util.Map;

import java.util.function.Function;
import java.util.stream.Collectors;

public class Anagram {
	public static void main(String[] args) {
		String str1 = "triangle";
		String str2 = "integral";
		// to ascll value
		Map<Character, Long> f1 = str1.chars().mapToObj(x -> (char) x)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		Map<Character, Long> f2 = str2.chars().mapToObj(x -> (char) x)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		boolean anagram = f1.equals(f2);

		System.out.println(anagram + " " + (anagram ? "are Anagram" : "are not Anagram"));

//		char[] a = str1.toCharArray();
//		char[] b = str2.toCharArray();

//		 Double i = new Double(257.5);
//         Double x = i.MAX_VALUE;
//         System.out.print(x);
	//	System.out.println(Instant.now());

	}

}