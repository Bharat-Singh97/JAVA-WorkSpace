package p1;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

public class Comman {
	public static void main(String [] args) {
		
		
		//Print the sum of two numbers.
        // BiConsumer
		BiConsumer<Integer, Integer>  sum = ( num1, num2) -> System.out.println("Sum of two number: " + (num1 + num2));
		
		sum.accept(5, 8);
		
		
		
		
		
		
		
		
	// Return the largest of two numbers.
		//BiFunction
		BiFunction<Integer, Integer, Integer> largest = (num1 , num2) -> {
			Integer large;
			if( num1 > num2) 
				large = num1;
			else 
				large = num2;
				
			return large;
		};
		
		System.out.println("Largest of two: " + largest.apply(5,7));
		
		
		
		
		
		
		
		// both numbers are even
		//BiPredicate

		// isEven is a higher order method
		BiPredicate<Integer, Integer> isEven = (num1, num2) -> num1 %2==0 && num2 % 2 == 0 ? true: false;
		
		System.out.println("Both nums are even:" + isEven.test(4,6));
		
		
		
		
		
		// Create a BinaryOperator<String> to concatenate two strings
		BinaryOperator<String> concat = (s1, s2) -> s1.concat(s2);
		System.out.println(concat.apply("Bharat", "Singh"));
		
		
		
		
		
		
		// UnaryOperator
		UnaryOperator<String> reverse = s -> new StringBuilder(s).reverse().toString();
		
		System.out.println("Reverse of the string: " + reverse.apply("123"));


	}
	

}
