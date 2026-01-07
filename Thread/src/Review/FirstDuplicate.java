package Review;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class FirstDuplicate {
	public static void main(String[] args) {
		int[] arr = {4, 5, 9, 1, 5, 9, 7};
		
		Set<Integer> s = new HashSet<>();
		
		Optional<Integer> duplicate = Arrays.stream(arr).boxed().filter(n->!s.add(n)).findFirst();
		
		System.out.println(duplicate.orElse(null));
		
		
		Set<Integer> s1 = new HashSet<>();
		
		List<Integer> unique = Arrays.stream(arr).boxed().filter(n->s1.add(n)).collect(Collectors.toList());
		
		System.out.println(unique);
	
	}

}
