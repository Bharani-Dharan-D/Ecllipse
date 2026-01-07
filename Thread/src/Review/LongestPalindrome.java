package Review;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LongestPalindrome {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("level", "hello", "madam", "racecar", "world", "noon");

		String palindrome = words.stream().filter(LongestPalindrome::isPalindrome)
				.max(Comparator.comparing(String::length)).orElse(null);

		System.out.println("Longest Palindrome =" + palindrome);
		
		String palindrome1 = words.stream()
				.filter(s-> { 
				String rev=new StringBuilder(s).reverse().toString();
				return s.equalsIgnoreCase(rev);
				})
				.max(Comparator.comparingInt(String::length)).orElse(null);
		System.out.println("Longest Palindrome =" + palindrome1);
	}

	public static boolean isPalindrome(String s) {
		return s.equalsIgnoreCase(new StringBuilder(s).reverse().toString());
	}


	
}
