package day21;

public class UseMyClass {
	public static void main(String[] args) {
		MyClass a = new MyClass();
		int[] c = { 1, 5, 8, 6, 7, 5 };
		Calculator b = a::findMax;
//		Calculator d = a::findMax1;
		System.out.println(b.getMax(c));
		//System.out.println(d.getMax(c));
	}

}

@FunctionalInterface
interface Calculator{
	public int getMax(int []a);
}					
class MyClass {
	public int findMax(int []b) {
		int max=0;
		for(int i=0;i<b.length;i++)
		if(b[i]>max)
			max=b[i];
		return max;
		
	}
//	public int findMax1(int []b) {
//	return 1;
//	}
}