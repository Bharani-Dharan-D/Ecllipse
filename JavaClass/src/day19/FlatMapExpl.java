package day19;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapExpl {
	public static void main(String []args) {
	List <Integer>num=Arrays.asList(5,2,1);
	List <Integer>num1=Arrays.asList(3,4,9,10);
	List<List<Integer>>merge=Arrays.asList(num, num1);
	List <Integer>arr=merge.stream().flatMap(x->x.stream()).collect(Collectors.toList());
	System.out.println(arr);
}
}
