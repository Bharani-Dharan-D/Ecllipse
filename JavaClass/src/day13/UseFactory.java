package day13;

public class UseFactory {
	public static void main(String []args) {
		Factory f=new Factory();
		f.setBrand("IBM");
		f.setProfit(45000);
		System.out.println(f.getBrand()+" "+f.getProfit());
	}

}
