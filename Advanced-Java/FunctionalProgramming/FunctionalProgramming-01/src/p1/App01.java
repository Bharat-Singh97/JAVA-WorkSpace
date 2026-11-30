package p1;

@FunctionalInterface

interface Sum {
	int doSum();
}


public class App01 {
	public static void main(String[] args) {
		
		Sum s1 = () -> {
			return 2+1;
		};
		
		System.out.println(	s1.doSum());
	}

}
