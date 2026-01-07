package day9;

public class UseEmployee6 {
	public static void main(String []args) {
		Employee e1=new Employee();
		Employee e2=new Employee();
		Employee e3=new Employee();
		Employee e4=new Employee();
		Employee e5=new Employee();
		Employee e6=new Employee();
		e1.name="Mahesh";
		e1.age=56;
		e1.gender="Male";
		e1.salary=45000;
		e1.experience=10;
		e2.name="Ganeshwaran";
		e2.age=45;
		e2.gender="Male";
		e2.salary=53000;
		e2.experience=12;
		e3.name="Mukesh";
		e3.age=61;
		e3.gender="Male";
		e3.salary=60000;
		e3.experience=15;
		e4.name="Kavithalayam";
		e4.age=40;
		e4.gender="Female";
		e4.salary=40000;
		e4.experience=8;
		e5.name="Gomathi";
		e5.age=23;
		e5.gender="Female";
		e5.salary=10000;
		e5.experience=2;
		e6.name="";
		e6.age=0;
		e6.gender="";
		e6.salary=0;
		e6.experience=0;
		Employee []emps= {e1,e2,e3,e4,e5};
		for(Employee e:emps)
		System.out.println(e.name+" "+e.age+" "+e.gender+" "+e.salary +" "+e.experience);
		System.out.println();
			int total=0;
		for(Employee e:emps) 
		total=total+e.salary;
		System.out.println("Total = "+total);
		System.out.println();
			for(Employee e:emps) {
		if(e.name.length()%2==0)
		System.out.println(e.name+" "+e.age+" "+e.gender+" "+e.salary +" "+e.experience);
		}
		System.out.println();
//			int max=emps[0].salary;
//		for(Employee e:emps) {
//		if(e.salary>max)
//		e6=e;
//		}
//		System.out.println(e6.name+" "+e6.age+" "+e6.gender+" "+e6.salary +" "+e6.experience);	
//		System.out.println();
//		}
		Employee m=e1;
		for(Employee e:emps) {
			if(e.salary>m.salary)
		m=e;
		}
		System.out.println(m.name+" "+m.age+" "+m.gender+" "+m.salary +" "+m.experience);	
		System.out.println();
		
			for(Employee e:emps) {
		if(e.gender.equals("Male"))
		System.out.println(e.name+" "+e.age+" "+e.gender+" "+e.salary +" "+e.experience);
		}
		System.out.println();
//		int maxi=emps[0].name.length();
//			for(Employee e:emps) {
//		if(e.name.length()>maxi) {
//		maxi=e.name.length();
//		e6=e;
//		}
//		}
//		System.out.println(e6.name+" "+e6.age+" "+e6.gender+" "+e6.salary +" "+e6.experience);
		Employee n=e1;
		for(Employee e:emps) {
			if(e.name.length()>n.name.length())
		n=e;
		}
		System.out.println(n.name+" "+n.age+" "+n.gender+" "+n.salary +" "+n.experience);	
}

}
