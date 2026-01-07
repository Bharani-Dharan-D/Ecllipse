package day12;

public class ArrPrime {
	public void aPrime(int []a) {
		for(int i=0;i<a.length;i++) {
			boolean is=true;
			for(int j=2;i<i;j++) {
				if(i%j==0) {
					is=false;
					break;
				}
			}
		}
	}

}
