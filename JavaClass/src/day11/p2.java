package day11;
//Unique Char
public class p2 {
	public static void main(String []args) {
		String name="bananas";
		char []ch=name.toCharArray();
		
		for(int i=0;i<ch.length;i++) 
			{
			
			for(int j=i+1;j<ch.length;j++) 
				{
				if(ch[i]==ch[j]) 
					{
					
					ch[j]='#';			
					}
				}
					if(ch[i]!='#')
					System.out.println(ch[i] );
				
			}
		
		}

}
