package Review;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WordOccurance {
	
	    public static void main(String[] args) {
	        String input = "Java Stream API in Java helps in processing stream in Java";

	        Map<String, Long> wordCount = Arrays.stream(input.split("\\s+"))
	                .map(x-> x.toLowerCase())
	                .collect(Collectors.groupingBy(
	                        Function.identity(), Collectors.counting()));

	        // Print duplicate words
	        wordCount.entrySet().stream()
	                .filter(entry -> entry.getValue() > 1)
	                .forEach(entry ->
	                        System.out.println(entry.getKey() + " : " + entry.getValue()));
	       
	       // wordCount.entrySet().stream().forEach(entry ->  System.out.print(entry.getKey() +" "));
	        
	    }
	}


