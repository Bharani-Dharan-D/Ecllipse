package Review;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MatrixSort {
	public static void main(String[] args) {
		int[][] matrix = { { 3, 1, 4 }, { 2, 5, 0 }, { 9, 7, 6 } };
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				for (int k = j + 1; k < matrix[i].length; k++) {
					if (matrix[i][j] > matrix[i][k]) {
						int temp = matrix[i][j];
						matrix[i][j] = matrix[i][k];
						matrix[i][k] = temp;
					}

				}
			}
		}
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();

		}

		List<Integer> num = Arrays.asList(1, 2, 2, 3, 3, 4, 5, 5, 6, 6);
		List<String> d = num.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet().stream().map(x ->"["+ x.getKey()+" ,"+x.getValue()+"]").toList();
		System.out.println(d);
		
		
		List<Integer> num1 = Arrays.asList(1,2,2,3,4);
		List<Integer> num2 = Arrays.asList(3,4,5,6,7);
		List<List<Integer>> sort = Arrays.asList(num1,num2);
		
		List<Integer>b= sort.stream().flatMap(x-> x.stream()).distinct().toList();
		System.out.println(b);
	}

}
