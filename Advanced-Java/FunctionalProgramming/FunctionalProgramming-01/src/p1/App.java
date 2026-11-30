package p1;

@FunctionalInterface

interface Sayable {
	void sayHello();
}


// old method
class Hello implements Sayable {
	
	@Override
	
	public void sayHello() {
		System.out.println("Krishna Krishna Krishna...");
	}
}

public class App {
	
	public static void main(String [] args) {
		
		Hello hello = new Hello();
		hello.sayHello();
		
		System.out.println("------------------------");
		
		Sayable s2 = new Sayable() {
			@Override
			
			public void sayHello() {
				System.out.println("Ram Ram Ram");
			}
		};
		
		s2.sayHello();
		
		// () --> { }
		
		Sayable ss = () -> {
			System.out.println("Hare Hare Hare");
			
		};
		
		ss.sayHello();
		
		Sayable st = () -> {System.out.println("Madhav"); };
		st.sayHello();

  }
	
}	