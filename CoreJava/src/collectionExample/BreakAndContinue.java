package collectionExample;

public class BreakAndContinue {

	
	public static void main(String[] args) {
		for(int i=0;i<20;i++) {
		if(i==15) {
			continue;
		}
		
		if(i==9) {
			break;
		}
		
		System.out.println(i);
		}
	}
}
