package day7;

public class CountOddEven {
	public static void main(String []args) {
		int oddCount=0, evenCount=0;
		for(int i=1;i<=10;i++) {
			if(i%2==0)
				evenCount++;
			else if(i%2==1)
				oddCount++;
		}
		System.out.println(evenCount);
		System.out.println(oddCount);
	}

}
