package day16;

public class Thar implements Car{
	public int rateOfInterest(int amt){
	int interest =amt+(amt*10/100);
	return interest;
}
	public String getBrand(String brand) {
	return brand.toUpperCase();
	}
	public int getPrice(int price) {
		
	return price;
	}
}
