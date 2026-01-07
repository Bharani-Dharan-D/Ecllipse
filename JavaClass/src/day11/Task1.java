package day11;

public class Task1 {
	public static void main(String []args) {
		String name="chennai is a big city and chennai is in tamilnadu";
		String []s=name.split(" ");
		int l=s.length;
		for(int i=0;i<l;i++) {
			
			for(int j=i+1;j<l;j++) {
				if(s[i].equals(s[j])) {
					s[j]="#";
					continue;
				}
			}
				if(s[i]!="#")
					System.out.print(s[i]+" ");
			}
		
		}
		
		
		
	}


