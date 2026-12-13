package com.codingquestions;
import  java.util.Scanner;

public class PrimeNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a num : ");
		int n = sc.nextInt();
		

       boolean isPrime = true;
       
       if(n<= 1 ) {
    	   isPrime = false;
       }
       
       for(int i = 2 ; i< n ; i++) {
    	   if(n % i == 0 ) {
    		   isPrime = false;
    	   }
    	      
       }
      
		if (isPrime) {
            System.out.println(n + " is a Prime Number");
        } else {
            System.out.println(n + " is not a Prime Number");
        }

        sc.close();

	}

}
