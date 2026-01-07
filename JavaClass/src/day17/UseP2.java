package day17;

import java.util.ArrayList;

public class UseP2 {

	public static void main(String []args) {
		P e1=new P(1, "Rajesh", 78000.5f, 1.5f, true);
		P e2=new P(2, "Ramya", 56777.25f, 2.5f, false);
		P e3=new P(3, "Mugil", 30200.90f, 4.0f, true);
		P e4=new P(4, "Gayathri", 63001.2f, 6.0f, false);
		P e5=new P(5, "Gugan", 78966.7f, 5.5f, true);		
		ArrayList<P>emp=new ArrayList<>();
		emp.add(e1);
		emp.add(e2);
		emp.add(e3);
		emp.add(e4);
		emp.add(e5);
		System.out.println(emp);
		System.out.println();
		for(int i=0;i<emp.size();i++)
			System.out.println(emp.get(i));
		for(P x:emp)
			System.out.println(x);
			emp.forEach(x->{
			System.out.println(x);	
			});
			System.out.println();
		for(int i=0;i<emp.size();i++) {
			if(emp.get(i).getName().length()%2==0)		
			System.out.println(emp.get(i));
		}
		for(P x : emp) {
			if(x.getName().length()%2==0)
				System.out.println(x);
			}
		emp.forEach(x->{
			if(x.getName().length()%2==0)
			System.out.println(x);
			
		});
		System.out.println();
		P e6 = null,e7=null;
		final P e8=null;
		float max=0;
		for(int i=0;i<emp.size();i++) {
			if(emp.get(i).getSalary()>max)		
			max=emp.get(i).getSalary();
			e6=emp.get(i);
		}
		System.out.println("Max Salary");
		System.out.println(e6);
		float max1=0;
		
		for(P x :emp) {
			if(x.getSalary()>max1) {
				max1=x.getSalary();
			e7=x;
			}
		}
		System.out.println(e7);
		
		
		//System.out.println(e8);
		System.out.println();
		for(int i=0;i<emp.size();i++) {
			if(emp.get(i).isMale()==true)
				System.out.println(emp.get(i));
		}
		for(P x: emp) {
			
			if(x.isMale()==true)
				System.out.println(x);
		}
		ArrayList<P>emp1=new ArrayList<>();
		emp.forEach(x->{
			if(x.isMale()==false)
				emp1.add(x);
								});
		
		for(int i=0;i<emp1.size();i++) {
			
				System.out.println(emp1.get(i));
		}
		System.out.println();
		ArrayList<String>empSal=new ArrayList<>();
		
		emp.forEach(x->{
			if(x.getId()%2==0)
				System.out.println(x);
			
		});
		emp.forEach(x->{
			if(x.getId()%2==1)
				empSal.add(x.getName());
			
								});
		System.out.println();
		System.out.println(empSal);
		for(P x:emp) {
			if(x.getId()%2==0)
				System.out.println(x);
		}
		empSal.forEach(x->{
			System.out.println(x);
		});
		for(P x:emp) {
			if(x.isMale()==true)
				x.setSalary((float) ( x.getSalary()+ (x.getSalary()*.1) ) );
			System.out.println(x);
		}
		emp.forEach(x->{
			if(x.isMale()==true)
				x.setSalary((float) ( x.getSalary()+ (x.getSalary()*.1) ) );
			System.out.println(x);
								});
	}
	}
	 class P {
		private int id;
		private String name;
		private float salary;
		private float experience;
		private boolean isMale;
		public int getId() {
			return id;
		}
		
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public float getSalary() {
			return salary;
		}
		public void setSalary(float salary) {
			this.salary = salary;
		}
		public float getExperience() {
			return experience;
		}
		public void setExperience(float experience) {
			this.experience = experience;
		}
		public boolean isMale() {
			return isMale;
		}
		public void setMale(boolean isMale) {
			this.isMale = isMale;
		}
		public P(int id, String name,float salary, float experience, boolean isMale) {
			this.id=id;
			this.name=name;
			this.salary=salary;
			this.experience=experience;
			this.isMale=isMale;
		}
		

		public String toString() {
			return id+" "+name+" "+salary+" "+experience+" "+isMale;
		
		}

	}

