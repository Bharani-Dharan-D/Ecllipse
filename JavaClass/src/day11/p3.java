package day11;
//Repeated char
public class p3 {
	public static void main(String []args) {
		String name="bananas";
		char []ch=name.toCharArray();
		
		for(int i=0;i<ch.length;i++) 
			{
			int count =0;
			for(int j=i+1;j<ch.length;j++) 
				{
				if(ch[i]==ch[j]) 
					{
					count++;
					ch[j]='#';			
					}
				}
					if(count>0 && ch[i]!='#')
					System.out.println(ch[i] );
			}
			}

}
