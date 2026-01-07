package day14;

public class Laptop {
	private String name;
	private String color;
	private int price;
	private Battery b;
	public Laptop(String name, String color, int price, Battery b)
	{
		this.name=name;
		this.color=color;
		this.price=price;
		this.b=b;
	}
		public String toString() {
			return name+" "+color+" "+price+" "+b;
		
		
	}

}
