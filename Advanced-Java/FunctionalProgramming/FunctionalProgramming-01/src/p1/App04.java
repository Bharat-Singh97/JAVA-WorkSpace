package p1;

@FunctionalInterface

interface Length {
	int giveLength(String s1);
}

public class App04 {
	
	public static void main(String [] args) {
		
		Length s2 = (String s1) -> {
			return s1.length();
		};
		
		System.out.println(s2.giveLength("Ram"));
		
	}

}
