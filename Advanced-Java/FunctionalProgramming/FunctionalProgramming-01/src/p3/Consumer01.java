package p3;

import java.util.function.Consumer;

public class Consumer01 {
	
	public static void main(String [] args) {
		
	    //🔹 Consumer<T> (accepts input, no return)

		// Print multiplication table of a given number.
		Consumer<Integer> table = n -> {
			for(int i = 1; i <= 10; i++) {
				System.out.println(n*i);
			}
			
		};
			
			table.accept(6);
			
		// Print whether a number is even or odd.	
		Consumer<Integer> evenOdd = (n) -> {
				if(n % 2 ==0) {
					System.out.println("Even");
				}else {
					System.out.println("Odd");
				}
			};
			
			evenOdd.accept(5);
			
			//Print ASCII value of each character in a string
			
			Consumer<String> asciiValue = (name) -> {
				for(int i = 0; i < name.length(); i++) {
					System.out.println((int)name.charAt(i));
					
				}
				
			};
			
			asciiValue.accept("Bharat");
			
			
			//Print sum of digits of a number.
			Consumer<Integer> digitSum = (n) -> {
				int sum = 0;
				while (n > 0) {
				int lastDigit = n %10;
				sum = sum + lastDigit;
				n= n/10;
				}
				
				System.out.println(sum);
			};
			
			digitSum.accept(123);
			
			
     //Print factorial of a number.
			
			Consumer<Integer> factorial = (n) -> {
				int fact = 1;
				if(n == 0) {
					System.out.println(fact);
				}else {
				
				for(int i = 1; i<=n; i++ ) {
					fact = fact * i;
					
				}
				
				System.out.println("Factorial of " + n + "=" + fact );
				
			}
				
			};		
			
			factorial.accept(5);
			
		 //Print whether a triangle is valid (angles sum = 180).
			
			
			Consumer<int []> sum= (arr) ->{
				 int add=0;
				for(int i=0;i<arr.length;i++) {
					add+=arr[i];
				}
				
				if(add == 180) 
				    System.out.println("triganle is valid:");
				else 
					System.out.print("Triangle is not valid");
				
				
				
			};
			
			int arr[]= {60,50,30};
			
			sum.accept(arr);

			
			
			
			}
	}	
	
