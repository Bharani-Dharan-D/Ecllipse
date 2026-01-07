package Review;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PartitionPrime {
	public static void main(String[] args) {
		List<Integer> num = IntStream.rangeClosed(1, 20).boxed().collect(Collectors.toList());
		
//		Map<Boolean, List<Integer>> prime = num.stream().collect(Collectors.groupingBy(PartitionPrime::isPrime));	
//		System.out.println("prime number" + prime.get(true));
//		System.out.println("Not prime number" + prime.get(false));
		
		Map<Boolean, List<Integer>> prime1 = num.stream().
				collect(Collectors.groupingBy(
						y->IntStream.range(2, y)
						.allMatch(x -> y % x != 0)));	
		
		System.out.println("prime number" + prime1.get(true));
		System.out.println("prime number" + prime1.get(false));
	}
//	public static boolean isPrime(int num) {
//		while (num < 1)
//			return false;
//		return IntStream.rangeClosed(2, (int) Math.sqrt(num)).allMatch(x -> num % x != 0);
//	}
}
