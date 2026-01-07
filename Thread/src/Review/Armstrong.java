package Review;

import java.util.stream.Stream;

public class Armstrong {
	public static void main(String[] args) {

		int num = 153;
		int powers = String.valueOf(num).length();
		Integer result = Stream.iterate(num, n -> n / 10).map(x -> x % 10).limit(powers)
				.mapToInt(x -> (int) Math.pow(x, powers)).sum();
		
		System.out.println(num + " is" + (num == result ? " an Armstrong number" : " not a armstrong number"));
		
	}

}
