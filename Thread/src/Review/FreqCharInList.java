package Review;
import java.util.*;
import java.util.stream.*;
public class FreqCharInList {
		    public static void main(String[] args) {
	        
		    	List<String> words = Arrays.asList("apple", "banana", "grape");

		    	Map<Character, Long> frequencyMap = words.stream()
	            // Convert each string into IntStream of chars
	            .flatMap(str -> str.chars().mapToObj(c -> (char) c))
	            // Group by character and count
	            .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

	        // Print result
	        frequencyMap.forEach((ch, count) -> 
	            System.out.println(ch + " : " + count));
	    }
	}



