package day11;
//Descending
public class P5 {
	public static void main(String []args) {
		int []ch= {1,4,2,5,3};
		for(int i=0;i<ch.length;i++) {
			for(int j=0;j<i;j++) {
				if(ch[i]>ch[j]) {
					int temp=ch[i];
					ch[i]=ch[j];
					ch[j]=temp;
					
					
				}
			}
		}

	for(int i=0;i<ch.length;i++)
		System.out.println(ch[i]);
	}
	}