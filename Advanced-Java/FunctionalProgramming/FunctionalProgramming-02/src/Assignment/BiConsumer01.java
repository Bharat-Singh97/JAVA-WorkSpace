package Assignment;

import java.util.function.BiConsumer;

// BiConsumer (accepts two inputs, no return)


public class BiConsumer01 {
	
	public static void main(String[] args) {
		
		//Print the sum of two numbers.
		
		BiConsumer<Integer, Integer> add = (n1, n2) -> System.out.println("Sum of two number : " + (n1 + n2));
		
		add.accept(5, 7);
		
		//Print the largest of two numbers.
		
		BiConsumer<Integer, Double> largest = (num1, num2) -> {
			
			if(num1 > num2)
				System.out.println("Num1 is largest: " + num1);
			else 
			     System.out.println("Num2 is largest: " + num2);
		};
		
		largest.accept(5, 4.0);
		
		
		
		
		//Print whether two numbers are equal or not.
		BiConsumer<Integer, Integer> isBothEqual = (n1, n2) -> {
			
			if(n1 == n2) {
				System.out.println("Both numbers  are equal");
			}else {
				System.out.println("Both number are Not equal");
			}
			
		};
		
		isBothEqual.accept(2, 5);
		
		
		//Print the multiplication table of a number up to a given limit.
		BiConsumer<Integer, Integer> table =(num1, limit) -> {
			for(int i = 1; i <= limit; i++) {
				System.out.println(num1 * i);
			}
			
		};
		
		table.accept(7,10);
		
		//Print the area of a rectangle (length and breadth).
		
		BiConsumer<Integer, Integer> area = (length, breadth) -> {
			System.out.println("Area of the reactangle: " + length * breadth);
		};
		
		area.accept(5, 7);




		

		

		
	}

}
