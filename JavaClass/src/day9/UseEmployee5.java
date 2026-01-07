package day9;

public class UseEmployee5 {
	public static void main(String []args) {
		Employee e1=new Employee();
		Employee e2=new Employee();
		Employee e3=new Employee();
		Employee e4=new Employee();
		Employee e5=new Employee();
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
		Employee []emps= {e1,e2,e3,e4,e5};
		String s=emps[0].name;
		int a=0;
		for(int i=0;i<emps.length;i++) {
			if(emps[i].name.length()>s.length()) {
				s=emps[i].name;
				a=i;
		}
		}
				System.out.println(emps[a].name+" "+emps[a].age+" "+emps[a].gender+" "+emps[a].salary +" "+emps[a].experience);

		}

}
