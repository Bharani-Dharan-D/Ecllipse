package day13;

public class UseAc {
	public static void main(String [] args) {
		Compressor c1=new Compressor();
		c1.setBrand("NEXO");
		c1.setCapacity(1200);
		Ac a=new Ac();
		a.setColor("Red");
		a.setPrice(4000);
		a.setCompressor(c1);System.out.println(a.getColor()+" "+a.getPrice()+" "+a.getCompressor().getBrand()+" "+a.getCompressor().getCapacity());
	}

}
