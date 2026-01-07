package day6;

public class task8 {
public static void main(String []args) {
	int time=65;
	if(0<time && time<12)
		System.out.println("Morning");
	else if(12<=time && time<16)
		System.out.println("Noon");
	else if(16<=time && time<19)
		System.out.println("Evening");
	else if(19<=time && time<24)
		System.out.println("Night");
	else 
		System.out.println("Invalid");
	
	
}
}
