package polymethocollec;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class map2 {

	
	public static void main(String[]args) {
		Map<Integer,String> ex = new HashMap<Integer,String>();
		ex.put(10,"java");
		ex.put(20, "spl");
		ex.put(30,"spl");
		ex.put(40, "sales");
		ex.put(40,"fire");
		Set<Integer> s = ex.keySet();
		//System.out.println(s);
		Collection<String> m = ex.values();		
		//System.out.println(m);
		
	Set<Entry<Integer,String>>  sd=  ex.entrySet();
	//System.out.println(sd);
	
	
		for(Entry<Integer,String> gh:sd) {
			System.out.println(gh);
		
		 
		
		System.out.println(gh.getValue());
		
		System.out.println(gh.getKey());
		}
			
		}
		
		
	
	}

