package day11;

public class Amstrong {
	public static void main(String []args) {
	int num=1634;
	int result=0;
	int temp=num;
	int original=num;
	int count=0;
	while(num!=0) {
		
		count++;
		num=num/10;
	}
	while(temp!=0) {
		int rem=temp%10;
		int power=1;
		for(int i=0;i<count;i++) {
			power=power*rem;
		}
		result=result+power;
		temp=temp/10;
		}
	if(original==result)
		System.out.println("Amstrong");
	else 
		System.out.println("Not an Amstrong");
	}
	

}
