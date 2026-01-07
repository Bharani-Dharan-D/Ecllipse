package day15;

public class UseSoftwareEngineer {
	public static void main(String []args) {
		SoftwareEngineer s=new SoftwareEngineer();
		s.name="varun";
		s.age=23;
		s.department="CSE";
		s.exp=8;
		CivilEngineer c=new CivilEngineer();
		c.name="Arun";
		c.age=24;
		c.salary=25000;
		c.degree="B.E";
	System.out.println(s.name+" "+s.age+" " +s.department+" "+s.exp+" "+c.name+" "+c.age+" "+ c.salary+" "+c.degree);
	}

}

