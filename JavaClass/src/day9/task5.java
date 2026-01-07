package day9;

public class task5 {
	public static void main(String []args) {
		String []n= {"Applesandkiwi","Banan","Oranges"};
		int max=n[0].length();
		for(int i=0;i<n.length;i++) { 
			if(n[i].length()>max)
		max=n[i].length();
		}
				System.out.println(max);

}
}
