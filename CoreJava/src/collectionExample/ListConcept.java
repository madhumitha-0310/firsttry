package collectionExample;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.Vector;

public class ListConcept {
	
	public static void main(String[] args) {
		
		
		List ls = new ArrayList();
		ls.add("madhu");
		ls.add("madhu");

		ls.add(true);
		ls.add('c');
		ls.add(2222);
		
		
		ls.add(2,4569);
		
		ls.size();
		//System.out.println(ls.size());
		System.out.println(ls.get(6));
		Set s= new LinkedHashSet();
s.addAll(ls);
//System.out.println(ls);


		
		//ls.set(0, "selva");
		
		
//		List<String> ls1 = new ArrayList();
//		
//		ls1.addAll(s);
		
		//System.out.println(ls1);

//		
//		for(int j=0;j<s1.size();j++) {
//			
//			
//			System.out.println(s.get(j));	
//			
//
//		}
//		
		
	
		




		
		
	}

}
