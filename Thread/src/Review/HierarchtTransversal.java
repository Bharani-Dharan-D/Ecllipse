package Review;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
public class HierarchtTransversal {
	
	    
	    // Recursive traversal using flatMap
	    public static Stream<Employee1> traverse(Employee1 e) {
	        return Stream.concat(
	            Stream.of(e), // include current employee
	            e.getSubordinates().stream().flatMap(HierarchtTransversal::traverse) // recurse
	        );
	    }

	    public static void main(String[] args) {
	        // Build hierarchy
	        Employee1 ceo = new Employee1("CEO");
	        Employee1 managerA = new Employee1("Manager A");
	        Employee1 managerB = new Employee1("Manager B");
	        Employee1 empA1 = new Employee1("Employee A1");
	        Employee1 empA2 = new Employee1("Employee A2");
	        Employee1 empB1 = new Employee1("Employee B1");

	        ceo.addSubordinate(managerA);
	        ceo.addSubordinate(managerB);
	        managerA.addSubordinate(empA1);
	        managerA.addSubordinate(empA2);
	        managerB.addSubordinate(empB1);

	        // Traverse hierarchy
	        List<String> allEmployees = traverse(ceo)
	                                    .map(Employee1::getName)
	                                    .collect(Collectors.toList());

	        System.out.println("All employees: " + allEmployees);
	    }
	}

	

	class Employee1 {
	    private String name;
	    private List<Employee1> subordinates;

	    public Employee1(String name) {
	        this.name = name;
	        this.subordinates = new ArrayList<>();
	    }

	  

		public String getName() {
	        return name;
	    }

	    public List<Employee1> getSubordinates() {
	        return subordinates;
	    }

	    public void addSubordinate(Employee1 managerA) {
	        subordinates.add(managerA);
	    }
	}


