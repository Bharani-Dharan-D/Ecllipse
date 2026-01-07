package day12;

public class Pal {
	public String palin(String a) {
		String rev="";
		for(int i=a.length()-1;i>=0;i--) {
			char c=a.charAt(i);
			rev=rev+c;
		}
		if(rev.equals(a))
			return "Palindrome";
		else
			return "Not a Palindrome";

	}

}
