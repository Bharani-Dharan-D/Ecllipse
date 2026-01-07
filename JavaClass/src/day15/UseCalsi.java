package day15;

class Calsi{
	public int add(int a, int b) {
		return a+b;
	}
	public int add(int a, int b, int c) {
		return a+b+c;
	}
	public String add(String a) {
		return ("length of String is "+a.length());
	}
	public int add(String a, String b) {
		int d=a.length()+b.length();
		return d;
	}
	
	}

public class UseCalsi {
	public static void main(String []args) {
		Calsi c=new Calsi();
		System.out.println(c.add("Apple"));
		System.out.println(c.add(1,5,9));
		System.out.println(c.add(10,20));
		System.out.println(c.add("Apple","Banana"));

}
}