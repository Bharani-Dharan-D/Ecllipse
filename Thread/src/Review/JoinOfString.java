package Review;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoinOfString {
	public static void main(String[] args) {
		String[] word = { "Java", "is", "fun", "to", "learn" };
		// by using Join method
		List <String> wd=Arrays.asList(word);
		String result1 = wd.stream().collect(Collectors.joining(" "));
		System.out.println(result1);
//		String result = Arrays.stream(word).collect(Collectors.joining(" "));
		

		// by using String method
		String[] words = { "Java", "is", "powerful" };
		String r1 = String.join(" ", words);
		System.out.println(r1);
	}

}
