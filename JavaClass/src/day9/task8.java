package day9;

public class task8 {
	public static void main(String []args) {
		String []n= {"Applesandkiwi","BanananAndBananas","Oranges"};
		String m=n[0];
		for(int i=0;i<n.length;i++) { 
			if(n[i].length()>m.length())
		m=n[i];
		}
				System.out.println(m);

}
}
