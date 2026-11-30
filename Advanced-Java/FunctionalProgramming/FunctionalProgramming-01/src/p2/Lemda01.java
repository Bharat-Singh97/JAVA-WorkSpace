package p2;

@FunctionalInterface

interface WelcomeMessage {
	void show();
}

public class Lemda01 {
	
	public static void main(String [] args) {
		
		WelcomeMessage s1 = () -> {System.out.println("Welcome");
	};
	
	s1.show();
	
	}

}
