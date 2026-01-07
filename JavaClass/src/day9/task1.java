package day9;

public class task1 {
	public static void main(String []args) {
		int []nums= {9,4,76,9,4};
		int max=0;	
		for(int i=0;i<nums.length-1;i++) {
			if(nums[i]>nums[i+1]) 
				max=nums[i];	
			else
				max=nums[i+1];
		}
			System.out.println(max);
			
	}

}
