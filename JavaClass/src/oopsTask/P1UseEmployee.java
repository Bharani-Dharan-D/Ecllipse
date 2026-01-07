package oopsTask;

public class P1UseEmployee {
	public static void main(String []args) {
		Employee e1=new Employee();
		Employee e2=new Employee();
		e1.setId(1);
		e1.setName("Mukesh");
		e1.setDept("Mechanical");
		e1.setAge(21);
		e1.setSalary(21000);
		e1.setRole("front line");
		e1.setAddress("Virugambakkam");
		e2.setId(2);
		e2.setName("Ganesh");
		e2.setAge(22);
		e2.setDept("CSE");
		e2.setSalary(35000);
		e2.setRole("Developer");
		e2.setAddress("AshokPillar");
		Address a=new Address();
		a.setdNumber("25A");
		a.setsName("RadhaRavi");
		a.settName("Tambaram");
		a.setDistrict("Chengalpattu");
		a.setState("TamilNadu");
		a.setPincode(600100);
		//e1.setAddress(a);
		//e2.setAddress(a);
		System.out.println(e1.getId()+" "+e1.getName()+" "+e1.getDept()+" "+e1.getAge()+" "+e1.getSalary()+" "+e1.getRole()+" "+a);
		System.out.println(e2.getId()+" "+e2.getName()+" "+e2.getDept()+" "+e2.getAge()+" "+e2.getSalary()+" "+e2.getRole()+" "+a);
	
	}
	}
class Address {
private String dNumber;
private String sName;
private String tName;
private String district;
private String state;
int pincode;
public String getdNumber() {
	return dNumber;
}


public void setdNumber(String dNumber) {
	this.dNumber = dNumber;
}


public String getsName() {
	return sName;
}


public void setsName(String sName) {
	this.sName = sName;
}


public String gettName() {
	return tName;
}


public void settName(String tName) {
	this.tName = tName;
}


public String getDistrict() {
	return district;
}


public void setDistrict(String district) {
	this.district = district;
}


public String getState() {
	return state;
}


public void setState(String state) {
	this.state = state;
}


public int getPincode() {
	return pincode;
}


public void setPincode(int pincode) {
	this.pincode = pincode;
}

public Address(String dNumber, String sName, String tName, String district,String state, int pincode) {
	super();
	this.dNumber = dNumber;
	this.sName = sName;
	this.tName = tName;
	this.district = district;
	this.state = state;
	this.pincode = pincode;
}



public Address() {
	// TODO Auto-generated constructor stub
}


public String toString() {
return dNumber+" "+sName+" "+tName+" "+district+" "+state+" "+pincode;
}
}

class Employee {

//**Initialization
private int id;
private String name;
private String dept;
private int age;
private int salary;
private String role;
private Address address;
private String address1;

//getter Setter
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
public String getDept() {
	return dept;
}
public void setDept(String dept) {
	this.dept = dept;
}
public int getAge() {
	return age;
}
public void setAge(int age) {
	this.age = age;
}
public int getSalary() {
	return salary;
}
public void setSalary(int salary) {
	this.salary = salary;
}
public String getRole() {
	return role;
}
public void setRole(String role) {
	this.role = role;
}
public String getAddress() {
	return address1;
}
public void setAddress(String a) {
	this.address1 = a;
}
//**Methods
//private Address address;
public String  showMessage() {
	System.out.println("Employee Program");
return null;
}
public String showEmployee() {
	System.out.println(id+name+dept+age+salary+role+address);
	return null;
}
	//**Constructor
	public Employee(int id, String name, String dept, int age, int salary, String role, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.age = age;
		this.salary = salary;
		this.role = role;
	    this.address=address;
	
}
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	
}
