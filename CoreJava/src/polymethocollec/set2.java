package polymethocollec;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class set2 {

	
	
	 public static void main (String[]arges) {
		 
		 List ex = new ArrayList();
		 Set ex1 = new LinkedHashSet();
		 
		 ex.add(10);
		 ex.add(20);
		 ex.add(30);
		 ex.add(40);
		 ex.add(50);
		 ex.add(50);
		 ex.add(10);
		 ex1.addAll(ex);
		 System.out.println(ex);
		 System.out.println(ex1);
		 int i = ex.size();  ex1.size();
		 System.out.println(i);
		 
		 
		 
	 }
}
