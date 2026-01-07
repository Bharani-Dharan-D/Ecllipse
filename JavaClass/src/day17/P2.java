package day17;
import java.util.LinkedList;
public class P2 {
	
	

	
		public static void main(String []args) {
			LinkedList<Integer>a=new LinkedList<>();
			a.add(10);
			a.add(23);
			a.add(65);
			a.add(98);
			System.out.println(a);
			a.set(0, 56);
			System.out.println(a.get(0));
//			a.set(0, 56);
			a.remove(0);
		System.out.println(a);
			System.out.println(a.size());
			a.add(56);
			System.out.println(a);
			LinkedList<String>b=new LinkedList<>();
			b.add("My");
			b.add("Name");
			b.add("is");
			b.add("Vijay");
			System.out.println(b);
			b.set(0, "His");
			System.out.println(b);
//			a.add(78);
//			System.out.println(a);
//			int max=0,min=a.get(0);
//			for(int i=0;i<a.size();i++) {
//				if(a.get(i)%2==0)
//					System.out.println(a.get(i));
//					if(a.get(i)>max)
//					max=a.get(i);
//					if(a.get(i)<min)
//						min=a.get(i);
//			}
//			System.out.println("max "+max);
//			System.out.println("min "+min);
//				
//			ArrayList<Integer>num=new ArrayList<>();
//			ArrayList<Integer>even=new ArrayList<>();
//			ArrayList<Integer>odd=new ArrayList<>();
//			for(int i=0;i<11;i++) {
//			num.add(i+10);
//			System.out.println(num.get(i));
//			if(num.get(i)%2==0) {
//				even.add(num.get(i));
//			
//			}
//			else
//				odd.add(num.get(i));
//			}
//			for(int i=0;i<even.size();i++)
//				System.out.println(even.get(i));
//			
//			odd.forEach(x->System.out.println(x));
			}
		}

		



