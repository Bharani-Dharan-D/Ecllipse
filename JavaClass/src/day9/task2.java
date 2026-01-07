package day9;

public class task2 {
	public static void main(String []args) {
	int []nums= {2,4,6,77,9};
	int max=nums[0];
	for(int i=0;i<nums.length;i++) {
		if(nums[i]>max)
		max=nums[i];
	}
	System.out.println(max);	
	}
}
