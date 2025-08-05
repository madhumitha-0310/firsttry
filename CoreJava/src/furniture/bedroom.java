package furniture;

public class bedroom {
	
	public  static void AC() {
		System.out.println("cool");
	}
   public  static void bed() {
	   System.out.println("king");
	   
   }
   public static  void wardrobe() {
	   System.out.println("queen");
	   
   }
   public static void main(String[]arges) {
	   bedroom obj = new bedroom();
	   obj.AC();
	   obj.bed();
	   obj.wardrobe();
	   
	   
	   
	   String s = "  I LovE My FriendS";
	   
	   String a = s.concat("sss");
	   System.out.println(a);
	   
	   boolean b = s.contains("m");
	   System.out.println(b);
	   
	   String r = s.replace("e", "s");
	   System.out.println(r);
	   
	   String d = s.substring(5,10);
	   System.out.println(d);
	   
	   String e= s.substring(8);
	   System.out.println(e);
	   
	   String f= s.toLowerCase();
	   System.out.println(f);
	   
	   String g = s.toUpperCase();
	   System.out.println(g);
	   
	   String t = s.trim();
	   System.out.println(t);
	   
	   int m = 23;
	   int n= 03;
	   int l = m *n;
	   System.out.println(l);
	   
	   char k = s.charAt(9);
	   System.out.println(k);
	   
	   int z = s.hashCode();
	   System.out.println(z);
	   
	   int v = s.indexOf("e");
	   System.out.println(v);
	   
	   int w = s.lastIndexOf(l);
	   System.out.println(w);
	   
	   
	   
	   
	   

   }
}
