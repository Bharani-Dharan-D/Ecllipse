package FinalizeDemo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentSample {
	
		 public static void main(String[] args) { 
		  List<Integer> a = new CopyOnWriteArrayList<>();
		
		//List<String> a = new CopyOnWriteArrayList<>();  
		
		 
		  a.add(12); 
		  a.add(13); 
		  a.add(14); 
		  a.add(13);
		  for(Integer x :a) { 
			  if(x%2==0)
		   a.remove(x); 
		  } 
		  System.out.println(a);  //refer the CopyOne class 
		 }
}
