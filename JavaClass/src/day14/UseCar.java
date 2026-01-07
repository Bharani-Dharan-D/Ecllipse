package day14;

public class UseCar {
	public static void main(String []args) {
		Engine e=new Engine();
		e.cc=1500;
		e.year=2020;
		Car c=new Car();
		c.brand="BMW";
		c.color="Red";
		c.Price=15000; 
		c.engine=e;
		System.out.println(c.engine.cc);
		
	}

}
class Engine {
int cc;
int year;

}
class Car {
	String brand;
	String color;
	int Price; 
	Engine engine;
	
	
}