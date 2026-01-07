
package day7;

public class task1 {
	public static void main(String []args) {
		String a="madam";
		String rev="";
		for(int i=a.length()-1;i>=0;i--)
			rev=rev+a.charAt(i);
		if(rev.equals(a))
		System.out.println("PALINDROME");
		else
			System.out.println("NOT A PALINDROME");
	}

}
