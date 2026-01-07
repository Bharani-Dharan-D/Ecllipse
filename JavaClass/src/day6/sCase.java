package day6;

public class sCase {
	public static void main(String []args) {
		char direction='W';
		switch (direction) {
		case 'N':
			System.out.println("North");
			break;
		case 'S':
			System.out.println("South");
			break;
		case 'E':
			System.out.println("East");
			break;
		case 'W':
			System.out.println("West");
			break;
			default :
				System.out.println("Invalid data");
		}
		
	}

}
