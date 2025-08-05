package Family;

public class murugan {

	public static void chitra() {
		System.out.println("amma");
		
	}
	public static void mahesh() {
		System.out.println("anna");
		
	}
	public static void preethi() {
		System.out.println("anni");
	}
	public static void rajeshwari() {
		System.out.println("grandma");
		
	}
	public static void main(String[]arges) {
		chitra();
		mahesh();
		preethi();
		rajeshwari();
		
		
		
	 String m = "   Murugan chitra mahesh preethi rajeshwari";
	 
	 String a= m.concat("family");
	 System.out.println(a);
	 
	 String b = m.replace("a", "w");
	 System.out.println(b);
	 
	 String c = m.substring(10,17);
	 System.out.println(c);
	 
	 String d= m.toUpperCase();
	 System.out.println(d);
	 
	 String e= m.toLowerCase();
	 System.out.println(e);
	 
	 String f= m.trim();
	 System.out.println(f);
	 
	 char g = m.charAt(15);
	 System.out.println(g);
	 
	 int h= m.indexOf("i");
	 System.out.println(h);
	 
	 int j= m.lastIndexOf("g");
	 System.out.println(j);
	 
	 int k = m.hashCode();
	 System.out.println(k);
	 
	 boolean l = m.contains("v");
	 System.out.println(l);
	 
	 int x = 10;
	 int y= 99;
	 int z = 69;
	 
	 int s = x+y*z;
	 System.out.println(s);
	 
	 
	 
	}
}

