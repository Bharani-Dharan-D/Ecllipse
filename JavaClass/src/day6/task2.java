package day6;

public class task2 {
	public static void main(String []args) {
		String name="gokul";
		boolean vow = true;
		if(vow==name.contains("a")||name.contains("e")||name.contains("i")||name.contains("o")||name.contains("u"))
			System.out.println(name+" contains vowels");
		else
			System.out.println(name+" dosen't contain vowels");
		
	}

}
