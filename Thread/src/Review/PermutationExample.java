package Review;

public class PermutationExample {
	public static void main(String[] args) {
		String a = "ABCD";

//		for (int i = 0; i < a.length(); i++) {
//			for (int j = 0; j < a.length(); j++) {
//				for (int k = 0; k < a.length(); k++) {
//					for (int l = 0; l < a.length(); l++) {
//						if (i != j && i != k && i != l && j != i && j != k && j != l && k != i && k != j && k != l
//								&& l != i && l != j && l != k) {
//							System.out.println(" " + a.charAt(i) + a.charAt(j) + a.charAt(k) + a.charAt(l));
//
//						}
//
//					}
//				}
//			}
//		}
		
		getValue(a,"");

	}

	public static void getValue (String a, String prefix) {
		if(a.length()==0) {
			System.out.println(prefix);
			return;
		}
		for(int i=0;i<a.length(); i++ )  {
			char ch = a.charAt(i);
			String r = a.substring(0,i)+ a.substring(i+1);
			getValue(r,prefix+ch);
		}
	}
}
