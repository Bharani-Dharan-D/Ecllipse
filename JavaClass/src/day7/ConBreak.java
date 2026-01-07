package day7;

public class ConBreak {
	public static void main(String []args) {
		for(int i=1;i<=10;i++)	{
			if(i==3) {
				continue;
			}
			else if(i==8) {
				break;
			}
			System.out.println(i);
			}
		}
	}


