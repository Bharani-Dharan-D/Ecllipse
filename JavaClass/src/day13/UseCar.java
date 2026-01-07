package day13;

public class UseCar {
	public static void main(String []args) {
		Engine e=new Engine();
		e.cc=12000;
		e.year=1950;
		Car c=new  Car();
		c.brand="BMW";
		c.color="Blue";
		c.price=120000;
		c.engine=e;
		System.out.println(c.brand+" "+c.color+" "+c.price+" "+c.engine.cc+" "+c.engine.year);
	}

}
