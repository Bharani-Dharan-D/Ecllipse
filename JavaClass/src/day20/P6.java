package day20;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class P6 {
	public static void main(String []args) throws IOException  {
		File java=new File("C:\\Users\\bhara\\OneDrive\\Desktop\\Name.txt");
		FileReader java1=new FileReader(java);
		int temp=0;
		while((temp=java1.read())!=-1)
		{
			System.out.print((char) temp);
		
		}

	}


}
