package day7;

public class PrimeNum {
	public static void main(String []args) {
		int b=6;
		boolean isPrime=true;
		for(int i=2;i<b;i++) {
			if(b%i==0) {
				isPrime=false;
			break;
			}
		}
		if(isPrime==true) 
			System.out.println("Prime Number");
			else
				System.out.println("Not a Prime");
		}
	}


