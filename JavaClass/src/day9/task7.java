package day9;

public class task7 {
	public static void main(String []args) {
		String []n= {"Applesandkiwi","BanananAndBananas","Oranges"};
		int max=n[0].length();
		String m=n[0];
		for(int i=0;i<n.length;i++) { 
			if(n[i].length()>max)
		m=n[i];
		}
				System.out.println(m);

}
}