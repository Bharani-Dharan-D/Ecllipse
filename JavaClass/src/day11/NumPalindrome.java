package day11;
//Number Palindrome
public class NumPalindrome {
	public static void main(String []args) {
	int num=21212;
	int rev=0;
	int org=num;
	while(num!=0) {
		int rem=num%10;
		rev=rev*10+rem;
		num=num/10;
	}
if(rev==org)
	System.out.println("Palindrome");
else
	System.out.println("Not a Palindrome");
}
}