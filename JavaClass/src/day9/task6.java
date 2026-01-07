package day9;

public class task6 {
	public static void main(String []args) {
		String []n= {"Applesandkiwi","Banan","Oranges"};
		char a;
		for(int i=0;i<n.length;i++) { 
			int l=n[i].length()-1;
			a=n[i].charAt(l);
		
				System.out.println("Last char of "+n[i]+" is "+a);
}
}
}