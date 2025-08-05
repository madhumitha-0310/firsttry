package vegetables;

import furniture.bedroom;

public class carrot extends bedroom{

	
	public void healthy() {
	      System.out.println("aaa");
	}
	      
	public void vitamin() {
		System.out.println("bbb");
	}
		
	public void immune() {
		System.out.println("ccc");
	}
	public void loseweight() {
		System.out.println("eee");
		
	}
	public void diabetes() {
		System.out.println("ddd");
		
	}
	public static void main(String[]args) {
		carrot obj = new carrot();
		obj.healthy();
		obj.immune();
		obj.loseweight();
		obj.diabetes();
		obj.vitamin();
		AC();
		bed();
		wardrobe();
		
		
	}
	
		
	
}
 

