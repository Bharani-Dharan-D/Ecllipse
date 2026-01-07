package day12;

public class FuncMain {
	public static void main(String []args) {
		Func func=new Func();
		func.add(10,5);
		func.sub();
		System.out.println(func.mul(10, 5));
		System.out.println(func.name());
	}

}
