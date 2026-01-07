package day11;

public class SecMax {
	public static void main(String []args) {
		int []num= {1,5,4,9,8};
		int max1=0;
		int max2=0;
				for(int i=0;i<num.length;i++) {
					for(int j=0;j<i;j++) {
						if(num[i]>num[j]) {
							max1=num[i];
							//max2=num[j];
						}
					}
				}
	
	System.out.println(max1);
	}
}
