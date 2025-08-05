package collectionExample;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SetConcept {

	
	public static void main(String[] args) {
		
		Set<String> s = new LinkedHashSet<String>();  // char - Character   int - Integer
		
		
		s.add("selva");
		s.add("selva");
		s.add("hari");
		s.add("arul");
		
		for(String g:s) {
			System.out.println(g);
		}
		
		System.out.println(s);
		
		
		
		
	
		
	}
}
