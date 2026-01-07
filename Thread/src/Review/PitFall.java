package Review;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PitFall {
public static void mian(String []args) {
	List<String> words = Arrays.asList("apple", "banana", "cherry", "date");

	// Pitfall: shared mutable state
	//StringBuilder builder = new StringBuilder();
	//words.parallelStream().forEach(builder::append); 
	// ❌ Race condition: builder is not thread-safe

	// Correct approach: use thread-safe collector
	String result = words.parallelStream()
	                     .collect(Collectors.joining(","));
	System.out.println(result);
	
	
//	1. Non-Associative Operations
//	2. Shared Mutable State
//	3. Order Sensitivity
//	4. Performance Misconceptions
//	5. Blocking Operations
//	6. Collector Pitfalls




}

}
