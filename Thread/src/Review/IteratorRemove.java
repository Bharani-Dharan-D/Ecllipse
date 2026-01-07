package Review;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class IteratorRemove {
	public static void main(String[] args) {
	 List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));

     Iterator<String> it = list.iterator();
     while (it.hasNext()) {
         String s = it.next();
         if (s.equals("B")) {
             it.remove(); // ✅ Safe removal
         }
     }

     System.out.println(list); // [A, C]
    
}
}