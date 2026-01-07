package day16;

public class D implements B,C{
public void add(int a, int b) {
	int c=a+b;
	System.out.println(c);
	}

public void sub(int a, int b) {
	
	int c=a-b;
	System.out.println(c);
	}

public void mul(int a, int b) {
	int c=a*b;
	System.out.println(c);
	}
}
