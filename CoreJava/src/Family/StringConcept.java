package Family;

public class StringConcept {

	
	public static void main(String[] args) {
		String s= "madhu";
		
	int length = s.length();
	char c= s.charAt(0);
	
	boolean b=s.contains("ad");  // most use
	String trim=s.trim();
	String substr=s.substring(1, 4);
	

	boolean bb=	s.startsWith("a");

	String upper=s.toUpperCase();
int index=	s.indexOf('a');
String replace=s.replace('a', 'd');
String concat=s.concat("mitha");

System.out.println(bb);

;
	
	
		
	}
}
