package day19;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
public class UseMobile {
	public static void main(String []args) {
		Mobile m1=new Mobile(1,"OPPO",45000,"red",true);
		Mobile m2=new Mobile(2,"Samsung",50000,"Silver",true);
		Mobile m3=new Mobile( 3,"OnePlus",60000,"Olive Green", false);
		Mobile m4=new Mobile(4,"iPhone", 65000,"Blue",true);
		Mobile m5=new Mobile(5,"Huawai",90001,"Yellow",true);
		Mobile m6=new Mobile(6,"Nokia",65001,"Silver",false);
		Mobile m7=new Mobile(7,"Lenovo",89000,"red",false);
		List<Mobile>m=Arrays.asList(m1,m2,m3,m4,m5,m6,m7);
		List<Mobile>mb=m.stream().filter(x->x.getPrice()>=65000).collect(Collectors.toList());
	System.out.println(mb);
	
	List<String>mb1=m.stream().map(x->x.getName()).collect(Collectors.toList());
	System.out.println(mb1);
	List<Mobile>mb2=m.stream().filter(x->x.isWarranty()).collect(Collectors.toList());
	System.out.println(mb2);
	List<Mobile>mb3=m.stream().limit(2).collect(Collectors.toList());
	System.out.println(mb3);
	List<Mobile>mb4=m.stream().skip(3).collect(Collectors.toList());
	System.out.println(mb4);
	int mb5=m.stream().map(x->x.getPrice()).max(Comparable::compareTo).get();
	System.out.println(mb5);
	int mb6=m.stream().map(x->x.getPrice()).min(Comparable::compareTo).get();
	System.out.println(mb6);
Mobile mb7=m.stream().max(Comparator.comparing(Mobile::getPrice)).get();
System.out.println(mb7);
Mobile mb8=m.stream().min(Comparator.comparing(Mobile::getPrice)).get();
System.out.println(mb8);
int mb9=(int) m.stream().filter(x->x.isWarranty()).count();
System.out.println(mb9);
long mb10= m.stream().filter(x->x.getPrice()>=60000 && x.getPrice()<=80000 ).count();
System.out.println(mb10);
List<Integer> mb11=m.stream().map(x->x.getPrice()).sorted().collect(Collectors.toList());
System.out.println(mb11);
List<String> mb12=m.stream().map(x->x.getName()).sorted().collect(Collectors.toList());
System.out.println(mb12);
List<Mobile> mb13=m.stream().sorted(Comparator.comparing(Mobile::getPrice)).collect(Collectors.toList());
System.out.println(mb13);
List<Mobile> mb14=m.stream().sorted(Comparator.comparing(Mobile::getPrice).reversed()).collect(Collectors.toList());
System.out.println(mb14);
Mobile mb15=m.stream().sorted(Comparator.comparing(Mobile::getPrice)).findFirst().get();
System.out.println(mb15);
Mobile mb16=m.stream().sorted(Comparator.comparing(Mobile::getPrice)).skip(5).findFirst().get();
System.out.println(mb16);
List<String> mb17=m.stream().map(x->x.getColor()).distinct().collect(Collectors.toList());
System.out.println(mb17);
long mb18=m.stream().map(x->x.getColor()).distinct().count();
System.out.println(mb18);
boolean mb19=m.stream().anyMatch(x->x.getId()==5);
System.out.println(mb19);
Set<String>mb20=m.stream().map(x->x.getColor()).collect(Collectors.toSet());
System.out.println(mb20);
Map<Integer,Mobile>mb21=m.stream().collect(Collectors.toMap(x->x.getId(),y->y));
System.out.println(mb21);
Integer sum=m.stream().collect(Collectors.summingInt(x->x.getPrice()));
System.out.println(sum);
Map<Boolean,Long>mb22=m.stream().collect(Collectors.groupingBy(x->x.isWarranty(),Collectors.counting()));
System.out.println(mb22);
IntSummaryStatistics mb23 = m.stream()
.collect(Collectors.summarizingInt(Mobile::getPrice));
System.out.println(mb23);
Integer mb24=m.stream().map(x->x.getId()).sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
System.out.println(mb24);
	}

}
class Mobile {
private int id;
private String name;
private int price;
private String color;
private boolean warranty;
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
public int getPrice() {
	return price;
}
public void setPrice(int price) {
	this.price = price;
}
public String getColor() {
	return color;
}
public void setColor(String color) {
	this.color = color;
}
public boolean isWarranty() {
	return warranty;
}
public void setWarranty(boolean warranty) {
	this.warranty = warranty;
}

public Mobile(int id, String name, int price, String color, boolean warranty) {
	super();
	this.id = id;
	this.name = name;
	this.price = price;
	this.color = color;
	this.warranty = warranty;
}

public String toString() {
	return id+" "+name + " " + price + " " + color + " " + warranty;
}	
	

}