package Review;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Duplicate {
	public static void main(String[] args) {
		String text = "programming";
		// Duplicate
		Map<Character, Long> a = text.chars().mapToObj(n -> (char) n)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
		a.entrySet().stream().filter(x -> x.getValue() > 1)
		.forEach(y -> System.out.println(y.getKey() + " occurs " + y.getValue() + " times"));
		
		long rc = a.values().stream().filter(x-> x>1).count();
		long nrc = a.values().stream().filter(x-> x==1).count();

		// first Duplicate for LinkedHashMap
		Character d = text.chars().mapToObj(x -> (char) x)
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,  Collectors.counting()))
				.entrySet().stream().filter(e -> e.getValue() > 1).map(x-> x.getKey()).findFirst().orElse(null);
		System.out.println("First duplicate value = " + d);

		System.out.println("Repeated count "+ rc);
		System.out.println("NonRepeated Count "+ nrc);
		
		String text1 = "developer";
		char b = text1.chars().mapToObj(n -> (char) n)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().filter(x -> x.getValue() > 1).map(x-> x.getKey()).findFirst().orElse(null);
		System.out.println("First duplicate value is = " + b);
		
		//Find first duplicate using streams and HashSet
		
		// Step 1: Convert string to LinkedList of characters
        LinkedList<Character> charList = text.chars()
                                              .mapToObj(c -> (char) c)
                                              .collect(Collectors.toCollection(LinkedList::new));

        // Step 2: Find first duplicate using streams
        Set<Character> seen = new HashSet<>();
        Optional<Character> firstDuplicate = charList.stream()
            .filter(c -> !seen.add(c))   // add returns false if already present
            .findFirst();                // get the first duplicate
        Set<Character> seen1 = new HashSet<>();
        Character firstDuplicate1 = charList.stream()
                .filter(c -> !seen1.add(c))   // add returns false if already present
                .findFirst().get();    
    	System.out.println(firstDuplicate1);
        // Step 3: Print result
        if (firstDuplicate.isPresent()) {
            System.out.println("First duplicate: " + firstDuplicate.get());
        } else {
            System.out.println("No duplicates found");
        }

		
	}

}
