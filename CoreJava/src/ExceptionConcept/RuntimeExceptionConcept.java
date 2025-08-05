package ExceptionConcept;

import java.util.Scanner;

public class RuntimeExceptionConcept {

	public static void main(String[] args) {
		
			//String s=null;
		//	System.out.println(s.length());   // null pointer
		
	//	System.out.println(1/0);    // arithmetic exception
		
		
	
	 Scanner sc= new Scanner(System.in); 
	 int u=sc.nextInt();
	 System.out.println(u); // inputmismatch
	 
	  String dd=sc.nextLine(); 
	 System.out.println(dd);
	 
		
		String s="2389a";
		
		
	// number format exception
		
		

		
		try {
			int h= Integer.parseInt(s); 
			
		}
		
		catch(NumberFormatException e) {
			System.out.println("nullt");
			int h= Integer.parseInt(s); 
			
		}
		
         catch(ArithmeticException e) {
			
			int h= Integer.parseInt(s); 
			System.out.println("arithm");
		}
		
		
         catch(Exception e) {
        	
			System.out.println("hello");
			int h= Integer.parseInt(s);
			System.out.println(h);
		}
		
		finally {
			int h= Integer.parseInt(s); 
			System.out.println(h);
		}
		
		
		
		
		
		

		
		
		
	}
}
