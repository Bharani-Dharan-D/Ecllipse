package day18;



import java.util.HashMap;


public class P1 {
	public static void main(String []args) {
		HashMap<Integer, String>lms=new HashMap<>();
		lms.put(1, "Java");
		lms.put(2, "Css");
		lms.put(3, "HTML");
		lms.put(4, "JS");
		lms.put(5, "React");
		System.out.println(lms);
		lms.remove(2);
		System.out.println(lms);
		System.out.println(lms.get(1));
		lms.put(4, "Angular");
		System.out.println(lms);
		System.out.println(lms.keySet());
		System.out.println(lms.values());
		lms.values().forEach(x->{
			if(x.length()%2==0)
				System.out.println(x);
			
		});
		lms.keySet().forEach(x->{
			if(lms.get(x).length()%2==0)
				System.out.println(lms.get(x));
			
		});
		
		
		HashMap<Integer, String>lms1=new HashMap<>();
		lms.keySet().forEach(x->{
			if(lms.get(x).length()%2==0) 
				lms1.put(x, lms.get(x));
				
			
		});
		HashMap<Integer, String>lms2=new HashMap<>();
		for(Integer x:lms.keySet()) {
			if(lms.get(x).length()%2==0)
			lms2.put(x, lms.get(x));
		
		}
		System.out.println(lms1);
	}

}
