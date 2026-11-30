package p1;

@FunctionalInterface

interface Sub {
	void doSub();
}

public class App02 {
	public static void main(String [] args) {
		
		Sub s2 = () -> {System.out.println(3-2);
	};
	
	s2.doSub();
}
}
	
