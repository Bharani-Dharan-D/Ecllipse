package day12;

public class Palindrome {
	public void pal(int a) {
	int b=a;
	int rev=0;
	
	while(a!=0) {
		int rem=a%10;
		rev=rev*10+rem;
		a/=10;
	}
	if(rev==b)
		System.out.println("Palindrome");
	else
		System.out.println("Not a Palindrome");

}
}
