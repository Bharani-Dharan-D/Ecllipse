package day18;

import java.util.HashMap;
import java.util.Iterator;

public class Task1 {
	public static void main(String []args) {
		Employee e1=new Employee(1, "Rajesh", 78000.5f, 1.5f, true);
		Employee e2=new Employee(2, "Ramya", 56777.25f, 2.5f, false);
		Employee e3=new Employee(3, "Mugil", 30200.90f, 4.0f, true);
		Employee e4=new Employee(4, "Gayathri", 63001.2f, 6.0f, false);
		Employee e5=new Employee(5, "Gugan", 78966.7f, 5.5f, true);		
		HashMap<Integer,Employee>emp=new HashMap<>();
		emp.put(e1.getId(), e1);
		emp.put(e2.getId(), e2);
		emp.put(e3.getId(), e3);
		emp.put(e4.getId(), e4);
		emp.put(e5.getId(), e5);
		int max=0;
		System.out.println(emp);
		for(int x: emp.keySet()) {
		if(emp.get(x).getSalary()>max) 
			max=(int)emp.get(x).getSalary();
				}
		if(max%2==0)
			System.out.println("Max Salary "+max+" is Even");
		else
			System.out.println("Max Salary "+max+" is Odd");	
	emp.keySet().forEach(x->{
		if(emp.get(x).isMale()==true)
			emp.get(x).setSalary(emp.get(x).getSalary()+200);
		
	});
	System.out.println(emp);
	HashMap<Integer,Employee>emp1=new HashMap<>();
	emp.keySet().forEach(x->{
		if(emp.get(x).isMale()==true)
			emp1.put(x, emp.get(x));
		
	});
	System.out.println(emp1);
	emp.values().forEach(x->{
		if(x.getSalary()>50000)
			x.setSalary((float) (x.getSalary()+x.getSalary()*0.1));
		
	});
	System.out.println(emp);
	
	/*Iterator<Employee>emps=emp.values().iterator();
	while(emps.hasNext()) {
		if(emps.next().getExperience()>4)
			emps.remove();
		
	}*/
	Iterator<Integer>emps1=emp.keySet().iterator();
	while(emps1.hasNext()) {
		if(emp.get(emps1.next()).getExperience()>4)
			emps1.remove();
		
	}
	
	System.out.println(emp);
	}
	}
	 class Employee {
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
		public Employee(int id, String name,float salary, float experience, boolean isMale) {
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




