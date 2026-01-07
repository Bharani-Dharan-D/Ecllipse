package day12;

public class Prime {
	public void prim(int a, int b) {
	
	if(a>b) {
		int t=a;
		a=b;
		b=t;
	}
	for(int i=a;i<=b;i++) {
		boolean isPrime=true;
		for(int j=2;j<i;j++) {
			if(i%j==0) {
				isPrime=false;
			break;
		}
		}
	
	if(isPrime==true)
		System.out.println(i);
	}	
}
}