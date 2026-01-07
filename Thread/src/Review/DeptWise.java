package Review;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class DeptWise {

		public static void main(String[] args) {
		Employee2 e1 = new Employee2(1258, "Karthik", 25, 2.5f, 30000, true, "Developer");
		Employee2 e2 = new Employee2(1157, "Raja", 28, 3.8f, 32000, true, "tester");
		Employee2 e3 = new Employee2(1358, "Naveen", 23, 1.1f, 32000, true, "Developer");
		Employee2 e4 = new Employee2(1485, "Naresh", 24, 1.8f, 22000, true, "Developer");
		Employee2 e5 = new Employee2(1421, "Yuvaraj", 23, 1.4f, 20000, true, "tester");

		List<Employee2> emp = Arrays.asList(e1, e2, e3, e4, e5);

		// second Maximum Object
		Map<String, List<Employee2>> Emp1= emp.stream().
				collect(Collectors.groupingBy
						(Employee2::getRole,
								Collectors.collectingAndThen
								(Collectors.toList(),
								x->{
									int maxi = x.stream()
									.map(Employee2::getSalary)
									.max(Comparable::compareTo)
									.get();			
							
						return x.stream().filter(y -> y.getSalary() == maxi).collect(Collectors.toList());
								})));			
						
		System.out.println(Emp1);	
		
		Map<String, Employee2> Emp2= emp.stream().
				collect(Collectors.groupingBy
						(Employee2::getRole,Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Employee2::getSalary)),Optional::get)));
		System.out.println("Emp2"+Emp2);	
		
		
		//1.
		Map<String, Employee2> topByDept = emp.stream()
				.collect(Collectors.groupingBy(Employee2::getRole, 
						Collectors.collectingAndThen
						(Collectors.toList(), 
						list -> list.stream()
						 .max(Comparator.comparing(Employee2::getSalary))
                        	.get()
                        
)));
		System.out.println("Top By Depart = " + topByDept);
		//2.
		Map<String, Employee2> topByDept1 = emp.stream()
			    .collect(Collectors.groupingBy(
			        Employee2::getRole,
			        Collectors.collectingAndThen(
			            Collectors.toList(),
			            list -> list.stream()
			                  .sorted(Comparator.comparing(Employee2::getSalary).reversed())
			                  .findFirst()
			                  .get()
			        )
			    ));

}
}

class Employee2 {
	private int id;
	private String name;
	private int age;
	private float exp;
	private int salary;
	private boolean isMale;
	private String role;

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

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public float getExp() {
		return exp;
	}

	public void setExp(float exp) {
		this.exp = exp;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public boolean isMale() {
		return isMale;
	}

	public void setMale(boolean isMale) {
		this.isMale = isMale;
	}

	public Employee2(int id, String name, int age, float exp, int salary, boolean isMale, String role) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.exp = exp;
		this.salary = salary;
		this.isMale = isMale;
		this.role = role;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "Employee2 [id=" + id + ", name=" + name + ", age=" + age + ", exp=" + exp + ", salary=" + salary
				+ ", isMale=" + isMale + ", role=" + role + "]";
	}
	

}

