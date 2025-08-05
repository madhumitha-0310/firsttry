package dataTypes;

public class DataType {

	public static void main(String[] args) {

// most commonly used
		String s="     madhumitha";   // size =10, index = n-1  , 10-1=9, index   startwith 0 
		String h=s.concat("mith");
		System.out.println(s);
		String tri = s.trim();
		System.out.println(tri);
		
		
		String upper=s.toUpperCase();
		System.out.println(upper);
		
		
		boolean bl= s.contains("w");
		System.out.println(bl);
		
		String yyy= s.replace("h", "t");
		System.out.println(yyy);
		
		String sub =s.substring(0, 5);
		System.out.println(sub);
		
		 
		char c='m';
		
		boolean b=true;   // validation
		int a=10;
		
		
		int bu=90;
		
		int total = a+bu;
		System.out.println(total);
		
		
		
		float f = 1.2f;
		double da= 1.0;
		long l=456666666;
		byte bb= 1;
		short ss = 12;
		
	}
}
