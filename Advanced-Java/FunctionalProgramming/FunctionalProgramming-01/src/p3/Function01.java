package p3;
import java.util.function.Function;

//🔹 Function<T,R> (input → output)


public class Function01 {
	public static void main(String [] args) {
		
		//Return the last digit of a number.
		Function<Integer, Integer> getLastDigit = num  -> {
			   return  num %10;
		};

			  System.out.println("Last Digit: " +getLastDigit.apply(198));
			  System.out.println("Last Digit: " + getLastDigit.apply(-195));
			  
			 //Return the second-last digit of a number.
           Function<Integer, Integer> getSecondLastDigit = num -> {
        	    return (num / 10)%10;        	    	
        	    
           };
           
           System.out.println("Second last digit: " + getSecondLastDigit.apply(1075));
			  
		//Return the first digit of a number.
           
           Function<Integer, Integer> getFirstDigit = num -> {
        	   while(num >=10) {
        		   num/=10;
        	   }
        	   return num;
        	   };
 			  System.out.println("FirstDigit: " + getFirstDigit.apply(2045));
 			  
 			  
 			  //Return the second digit of a number.
 			  
 			  Function<Integer, Integer> getSecondDigit = num -> {
 				  if(num < 10 ) return -1;
 				  while(num >=100) {
 					  num/=10;
 				  }
 				  return num %10;
 			  };
 			  
 			  System.out.println("Second Digit: " + getSecondDigit.apply(1248));
 			  
 			  
 			  //Return sum of digits of a number.
              Function<Integer, Integer>  getDigitSum = num -> {
            	  int sum = 0;
            	  while(num > 0) {
            		  sum += num%10;
            		 num/=10; 
            	  }
            	  return sum;
              };
              
              System.out.println("Digit sum: " + getDigitSum.apply(125));
              
              //Return average of digits of a number.
              Function<Integer, Double> average = num -> {
            	  int sum = 0;
            	  int cnt = 0;
            	  
            	  while ( num > 0) {
            		  sum += num %10;
            		  cnt++;
            		  num /=10;
            	  }
            	  return (double)sum / cnt;
              };
              
              System.out.println("Average of the Digits:" + average.apply(14));
              
              //Return reverse of a number.

              Function<Integer, Integer> reverse = num -> {
            	  System.out.println("Original Number: " + num);
            	  int reverseNum = 0;
            	  while(num > 0) {
            		  int lastDigit = num % 10;
            		  
            		  reverseNum = reverseNum *10 + lastDigit;
            		  
            		  num /=10;
            		  
            		  
            	  }
            	  return reverseNum;
              };
              
              System.out.println("Reverse number: " + reverse.apply(102));
              
              //Return factorial of a number.
              
              Function<Integer, Integer> factorial = num -> {
            	  int fact = 1;

            	  
            	  
            	  if(num < 0) {
            		  System.out.println("Negative number don't have factorial");
            		  return -1;
            	  }
            	  for(int i = 1; i <= num; i++) {
            		  
            		  fact *= i;
            		  
            	  }
            	  
            	  
            	  return fact;
            	  
            	  
              };
              
              System.out.println("Facotrial of the number: "  + factorial.apply(5));
        



           

		
	}

}
