package Review;

public class RightHighValue {
	public static void main(String[] args) {
		int[] arr = { 16, 17, 4, 3, 5, 2 };
		int n = arr.length;

		int maxRight = -1;

		for (int i = n - 1; i >= 1; i--) {
			int temp = arr[i];
			arr[i] = maxRight;
			if (temp > maxRight)
				maxRight = temp;
		}

		for (int num : arr) {
			System.out.print(num + " ");
		}
	}
}
