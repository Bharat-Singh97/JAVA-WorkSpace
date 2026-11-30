package p3;
import java.util.function.Predicate;

public class Predicate01 {
	public static void main(String [] args) {
		// Predicate<T> (input → boolean)
		
		//Check if a number is prime.
        Predicate<Integer> primeOrNot = num -> {
        	if(num == null || num <=1) {
        		return false;
        	}
        	
        	
        	for(int i = 2; i <= Math.sqrt(num); i++) {
        		if(num % i == 0) {
        			return false;
        		
        		}
        	}
        	
        	return true;
        	
        };
        
        System.out.println(primeOrNot.test(2));

	}

}
