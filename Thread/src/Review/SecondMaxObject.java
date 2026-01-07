package Review;

import java.util.*;
import java.util.stream.*;

public class SecondMaxObject {
	public static void main(String[] args) {
		Employee e1 = new Employee(1258, "Karthik", 25, 2.5f, 30000, true, "Developer");
		Employee e2 = new Employee(1157, "Raja", 28, 3.8f, 32000, true, "tester");
		Employee e3 = new Employee(1358, "Naveen", 23, 1.1f, 32000, true, "Developer");
		Employee e4 = new Employee(1485, "Naresh", 24, 1.8f, 22000, true, "Developer");
		Employee e5 = new Employee(1421, "Yuvaraj", 23, 1.4f, 20000, true, "tester");

		List<Employee> emp = Arrays.asList(e1, e2, e3, e4, e5);

		// second Maximum Object
		Employee e = emp.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1).findFirst()
				.orElse(null);
		System.out.println("Second max salary Employee : " + e.getName() + " " + e.getSalary());

		// maximum salary getting employee in each department
		Map<String, List<String>> maxsalbydept = emp.stream()
				.collect(Collectors.groupingBy
						(Employee::getRole,
								Collectors.collectingAndThen
								(Collectors.toList(), x -> {
							 int max = x.stream()
							.map(Employee::getSalary)
							.max(Comparable::compareTo)
							.get();			
					
				return x.stream().filter(y -> y.getSalary() == max).map(y -> y.getName() + "," + y.getSalary())
							.toList();
				})));

		System.out.println(maxsalbydept);

				
		
		// Find the maximum value object based on the inputs
		Employee f1 = emp.stream().max(Comparator.comparingInt(Employee::getSalary)).orElse(null);
		System.out.println("Maximum value Object = " + f1.getName() + "," + f1.getSalary());

		// Increment salary
		List<Employee> a = emp.stream().filter(x -> x.getRole().equalsIgnoreCase("tester") && x.getExp() > 2)
				.peek(x -> x.setSalary((x.getSalary() * 10 / 100) + x.getSalary())).collect(Collectors.toList());
		a.forEach(x -> System.out.println(x.getName() + " " + x.getSalary()));

		// Find Department with Highest Average Salary

		Map<String, Double> highavg = emp.stream()
				.collect(Collectors.groupingBy(Employee::getRole, Collectors.averagingInt(Employee::getSalary)));
		Map.Entry<String, Double> avg = highavg.entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
		System.out.println("Average: "+ avg);
		

		List<Employee> a1 = emp.stream().filter(x -> x.getRole().equalsIgnoreCase("tester") && x.getExp() > 2)
				.map(x -> {
					int i = ((x.getSalary() * 10 / 100) + x.getSalary());
					x.setSalary(i);
					return x;

				}).collect(Collectors.toList());
		System.out.println(a1.get(0).getName() + " " + a1.get(0).getSalary());

		Map<String, List<Employee>> topByDept = emp.stream().collect(
				Collectors.groupingBy(Employee::getRole, Collectors.collectingAndThen(Collectors.toList(), list -> list
						.stream().sorted(Comparator.comparingInt(Employee::getSalary).reversed()).skip(1).limit(2).toList())));
		System.out.println("Top By Depart = " + topByDept);

		Map<String, Object> topByDep = emp.stream().collect(
				Collectors.groupingBy(Employee::getRole, Collectors.collectingAndThen(Collectors.toList(), list -> list
						.stream().map(Employee::getSalary).sorted(Comparator.reverseOrder()).limit(1).toList())));
		System.out.println(topByDep);
	}

}

class Employee {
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

	public Employee(int id, String name, int age, float exp, int salary, boolean isMale, String role) {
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
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", exp=" + exp + ", salary=" + salary
				+ ", isMale=" + isMale + ", role=" + role + "]";
	}
	

}
