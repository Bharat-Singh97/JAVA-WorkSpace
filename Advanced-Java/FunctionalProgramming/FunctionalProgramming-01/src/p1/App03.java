package p1;

@FunctionalInterface

interface Run {
	void runFast(String s1);
}

public class App03 {
	public static void main(String [] args) {
	
	Run s2 = (String s1) -> {System.out.println(s1); };
	s2.runFast("Ram");
	
}
}

