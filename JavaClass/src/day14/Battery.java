package day14;

public class Battery {
	private int id;
	private int storage;
	private String mah;
	public Battery(int id, int storage, String mah)
	{
		this.id=id;
		this.storage=storage;
				this.mah=mah;
	}
	public String toString() {
		return id+" "+storage+" "+mah;
	}

}
