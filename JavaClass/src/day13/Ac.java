package day13;

public class Ac {
	private String color;
	private int price;
	private Compressor compressor;
	public void setColor(String color) {
		this.color=color;
	}
	public void setPrice(int price) {
		this.price=price;
	}
		public void setCompressor(Compressor c) {
			this.compressor=c;
		}
		public String getColor() {
			return color;
		}
		public int getPrice() {
			return price;
		}
		public Compressor getCompressor() {
			return compressor;
		
	}

}
