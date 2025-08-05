package collectionExample;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class MapConcept {
	
	public static void main(String[] args) {
		
		Map<String, String> mp = new TreeMap<>();
		
		mp.put("roll no 1", "madhu");
		mp.put("roll no 2", "selva");

		mp.put("roll no 3", "raj");

		mp.put("roll no 4", "hari");
		
	//	System.out.println(mp.get("roll no 3"));  // case sensitive
		
		
//		System.out.println(mp);
//		
//		String s = "madhu";
//		String h= "selva";
//		System.out.println(s.hashCode());
//		System.out.println(h.hashCode());
		
    Set<Entry<String,String>> p= mp.entrySet();
    
    for(Entry<String,String> sd:p) {
    	System.out.println(sd.getKey());
    	System.out.println(sd.getValue());
    }


		
		
	}

}
