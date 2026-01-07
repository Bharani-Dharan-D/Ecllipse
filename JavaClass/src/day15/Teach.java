package day15;

public class Teach extends Hum{
	private int salary;
	private int experience;
	public Teach(String name, int age,int salary, int experience) {
		super(name, age);
		this.salary=salary;
		this.experience=experience;
	}
	public String toString() {
		return super.toString()+" Salary:"+salary+" Experience:"+experience;
	}
	public void setSalary(int salary) {
		this.salary=salary;
	}
		public void setExperience(int experience) {
			this.experience=experience;
	}
		public int getSalary() {
			return salary;
	}
		public int getExperience() {
			return experience;
	}
		

}
