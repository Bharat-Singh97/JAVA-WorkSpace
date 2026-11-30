package p2;

@FunctionalInterface

interface MultiplicationOperation {
	int multiply(int a, int b);
}

public class Lemdba04 {
	public static void main (String [] args) {
		
		MultiplicationOperation s1 = (int a , int b) -> { return a * b; 
	};
	
	System.out.println(s1.multiply(5,7));
	}

}
