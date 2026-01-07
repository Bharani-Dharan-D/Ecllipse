package day21;
//Functional Interface
public class UseCalci {
	public static void main(String []args) {
		Calculation add=(x,y)->x+y;
		System.out.println(add.math(5,3));
		Calculation sub=(x,y)->x-y;
		System.out.println(sub.math(9,2));
		Calculation max=(x,y)->{
			if(x>y)
				return x;
			else 
				return y;
		};
		System.out.println(max.math(8,5));
	}
	
}

@FunctionalInterface
interface Calculation{
	
	public int math(int a, int b);
}
