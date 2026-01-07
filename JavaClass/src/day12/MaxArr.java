package day12;

public class MaxArr {
	public int arr(int []a) {
		int max=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) 
				max=a[i];
		}
		return max;
	}

}
