package p3;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.function.Supplier;

public class Supplier01 {
	
	
	    // Supplier<T> (no input, returns value)


	public static void main(String[] args) {
		
		//Supply a fixed circle area (radius = 5).
		
		Supplier<Double> areaOfCircle = () -> {   
			return Math.PI *  Math.pow(5,2);
		};
			System.out.println("Circle Area (radius =5): " + areaOfCircle.get());
			
     //Create a Supplier<String> that returns your name.
    Supplier<String> name = () -> "Bharat";
    
    String myName = name.get();
    System.out.println(myName);
    
    
    //Create a Supplier<Long> that returns current time 
    //using:System.currentTimeMillis() {
    
    Supplier<Long> time = () ->  System.currentTimeMillis();
    Long currentTime = time.get();
    System.out.println(currentTime + "Total mili sec");

    ZonedDateTime dateTime = Instant.ofEpochMilli(currentTime).atZone(ZoneId.systemDefault());
    System.out.println("Readable Time: " + dateTime);
    
    
    
      //Create a Supplier<Integer> that returns a random number.
    
    Supplier<Integer> random = () ->  (int)(Math.random() * 100) +1;
    
    System.out.println("Random Number: " + random.get());

	   }
	

	}


