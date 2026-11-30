package p2;

@FunctionalInterface

interface AdditionOperation {
	int add(int a, int b);
}

public class Lembda03 {

	public static void main(String [] args ) {
		
		AdditionOperation s1 = (int a , int b) -> {return a + b; 
	};
	
	System.out.println(s1.add(5, 7));
	}
}
