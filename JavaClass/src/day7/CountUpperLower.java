package day7;

public class CountUpperLower {
	public static void main(String []args) {
		String name="OneSoft";
		int uc=0,lc=0;
		for(int i=0;i<=name.length()-1;i++) {
			char a=name.charAt(i);
			if(a>='A' && a<='Z')
				uc++;
			else
				lc++;
		}
		System.out.println(uc);
		System.out.println(lc);
	}

}
