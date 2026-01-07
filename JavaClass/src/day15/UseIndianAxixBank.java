package day15;

 class Bank{
	public int rateOfInterest(int amt) {
	
		return amt*10/100;
	}
}
 class AxisBank extends Bank{
	public int rateOfInterest(int amt){
		return amt*15/100;
	}
}
 class IndianBank extends Bank{
	public int rateOfInterest(int amt){
		return amt*12/100;
	}
}
public class UseIndianAxixBank {
public static void main(String []args) {
	IndianBank i=new IndianBank();
	System.out.println(i.rateOfInterest(10000));
	AxisBank a=new AxisBank();
	System.out.println(a.rateOfInterest(10000));
	Bank b=new Bank();
	System.out.println(b.rateOfInterest(10000));
}

}
