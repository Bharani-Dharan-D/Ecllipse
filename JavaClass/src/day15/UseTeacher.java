package day15;

public class UseTeacher {
	public static void main(String []args) {
		Teacher t=new Teacher();
		t.name="Varun";
		t.age=23;
		t.gender="Male";
		t.role="Trainer";
		t.salary=23000;
		System.out.println(t.name+" "+t.age+" "+t.salary+" "+t.gender+" "+t.role);
	}

}
