package day9;

public class Prime {
	public static void main(String []args) {
		boolean isPrime=true;
		//for(int i=2;i<=10;i++) {
			for(int j=2;j<7;j++) {
				//if(i!=j) {
				if(8%j==0)
					isPrime=false;
			}
			
			if(isPrime==true)
				System.out.println(isPrime);
			}
	}


