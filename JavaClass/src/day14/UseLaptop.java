package day14;

public class UseLaptop {
	public static void main(String [] args) {
		Battery b1=new Battery(25,25000,"200mah");
		Laptop L=new Laptop("DELL","BLACK",15000,b1);
		System.out.println(L);
	}

}
