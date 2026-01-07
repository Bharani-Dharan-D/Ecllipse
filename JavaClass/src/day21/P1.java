package day21;

import java.util.Optional;

//Optional
public class P1 {
public static void main(String []args) {
	String a="Bharani";
	String b=null;
	Optional<String>a1=Optional.of(a);
	System.out.println(a1);
//	Optional<String>b1=Optional.of(b);
//	System.out.println(b1);
	Optional<String>a2=Optional.ofNullable(a);
	System.out.println(a2);
	Optional<String>b2=Optional.ofNullable(b);
	System.out.println(b2);
	boolean a3=a2.isPresent();
	System.out.println(a3);
	boolean b3=b2.isPresent();
	System.out.println(b3);
	boolean a4=a2.isEmpty();
	System.out.println(a4);
	boolean b4=b2.isEmpty();
	System.out.println(b4);
}
}
