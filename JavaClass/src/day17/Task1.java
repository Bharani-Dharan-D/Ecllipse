package day17;

import java.util.ArrayList;
import java.util.Iterator;

public class Task1 {
	public static void main(String []args) {
	
	BeanTask1 s1=new BeanTask1(1,"PETERENGLAND", 450, "M", "cotton", false);
	BeanTask1 s2=new BeanTask1(2,"DENIM", 750, "S", "linen", false);
	BeanTask1 s3=new BeanTask1(3,"LIFESTYLE", 896,"XL", "semocotton", true);
	BeanTask1 s4=new BeanTask1(4,"MAX", 369, "XXL", "polister", true);
	BeanTask1 s5=new BeanTask1(5,"TREND", 980, "L", "nylon", false);
	BeanTask1 s6=new BeanTask1(6,"BIGBAND", 421, "M", "silk", false);
	BeanTask1 s7=new BeanTask1(7,"NETPLAY", 780, "XXL", "muslin", false);
	BeanTask1 s8=new BeanTask1(8,"POLO", 250, "L", "cotton", true);
	ArrayList<BeanTask1> shirt =new ArrayList<>();
	shirt.add(s1);
	shirt.add(s2);
	shirt.add(s3);
	shirt.add(s4);
	shirt.add(s5);
	shirt.add(s6);
	shirt.add(s7);
	shirt.add(s8);
for(int i=0;i<shirt.size();i++)	{
	int a=shirt.get(i).getBrand().length();
	if(a%2==0) {
		System.out.print(shirt.get(i).getBrand().charAt((a/2)-1));
		System.out.println(shirt.get(i).getBrand().charAt(a/2));
	}
	else
		System.out.println(shirt.get(i).getBrand().charAt(shirt.get(i).getBrand().length()/2));
}
System.out.println();
int max=0;
for(BeanTask1 x: shirt) {
	if(x.getPrice()>max) 
		max=x.getPrice();
}
if(max%2==0)
	System.out.println("Maximum Price "+max+" is even");
else
	System.out.println("Maximun Price "+max+" price is odd	");
System.out.println();
  
for(BeanTask1 x: shirt) {
	
	if(x.getFabric().equals("cotton")) 
		x.setPrice((int) (x.getPrice()-x.getPrice()*.05));
	System.out.println(x);
}
System.out.println();
ArrayList<BeanTask1> shirtSize =new ArrayList<>();
shirt.forEach(x->{
	if(x.getSize().equals("M")) {
		shirtSize.add(x);
		System.out.println(x);
	}
		});
System.out.println();
ArrayList<BeanTask1> CheckedShirt =new ArrayList<>();
shirt.forEach(x->{
	if(x.isChecked()==true && x.getPrice()<500) {
		CheckedShirt.add(x);
		System.out.println(x);
	}
		});
System.out.println();
for(int i=0;i<shirt.size();i++) {
	if(shirt.get(i).getSize().equals("S")) {
		shirt.remove(i);
		
	}
		}
shirt.forEach(x->{
				System.out.println(x);
});
System.out.println();
shirt.forEach(x->{
	if(x.getBrand().length()<=4) {
			System.out.print(x.getBrand().charAt(0)+" ");
		System.out.println(x.getBrand().charAt(x.getBrand().length()-1));
	}
	else
		for(int i=1;i<x.getBrand().length()-1;i++) {
			char a=	x.getBrand().charAt(i);
			System.out.print(a);
		
		}
	System.out.println();
		});
System.out.println(shirt);
Iterator<BeanTask1>emps1=shirt.iterator();
while(emps1.hasNext()) {
	if(emps1.next().getFabric().equals("cotton"))
		emps1.remove();
}
System.out.println(shirt);
}
}
class BeanTask1{
	int id;
	String brand;
	int price;
	String size;
	String fabric;
	boolean isChecked;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getSize() {
		return size;
	}
	public void setSize(String size) {
		this.size = size;
	}
	public String getFabric() {
		return fabric;
	}
	public void setFabric(String fabric) {
		this.fabric = fabric;
	}
	public boolean isChecked() {
		return isChecked;
	}
	public void setChecked(boolean isChecked) {
		this.isChecked = isChecked;
	}
	public BeanTask1(int id, String brand, int price, String size, String fabric, boolean isChecked) {
		super();
		this.id = id;
		this.brand = brand;
		this.price = price;
		this.size = size;
		this.fabric = fabric;
		this.isChecked = isChecked;
	}
	public String toString() {
		return id+" "+brand+" "+price+" "+size+" "+ " "+fabric+" "+isChecked;
	}
	}
	
