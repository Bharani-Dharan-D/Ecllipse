package day9;

public class task3 {
	public static void main(String []args) {
		String []n= {"Apples","Banan","Orange"};
		for(int i=0;i<n.length;i++) {
			if(n[i].length()%2==0)
				System.out.println(n[i]);
		}
	}

}
