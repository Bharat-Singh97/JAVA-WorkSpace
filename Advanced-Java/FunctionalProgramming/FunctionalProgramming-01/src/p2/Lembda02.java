package p2;

@FunctionalInterface

interface SquareOperation {
	int square(int number);
}

public class Lembda02 {
	public static void main(String [] args) {
		
		SquareOperation s1 = (int n) -> { return n*n;
	};
	
	System.out.println(s1.square(5));
	}
}
	
