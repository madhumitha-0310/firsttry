package Polymorphism;

public class MethodOverloading {

	private void madhu(int a) {
		System.out.println(10);
	}
	
	private void madhu(String b) {
System.out.println("string");
	}
	
	private void madhu(boolean c) {
System.out.println(true);
	}
	
	private void madhu(char d) {
System.out.println('d');
	}
	
	private void madhu(char d, boolean e) {
System.out.println("character and boolean");
	}
	
	
	public static void main(String[] args) {
		MethodOverloading t = new MethodOverloading();
		t.madhu('r', false);
	}
	
}
