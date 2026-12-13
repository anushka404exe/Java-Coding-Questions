package com.codingquestions;
import java.util.Scanner;
public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter ur num: ");
		int n = sc.nextInt();
		long fact = n;
		
		for (int i = 1 ; i <=n ; i++) {
			
			fact = fact *i;
			
		}
		System.out.println("factorial of " +n + " is: " +fact);	
		
		sc.close();

	}

}


     /*  while loop 
      * Scanner sc = new Scanner(System.in);
		
		System.out.println("enter ur num: ");
		int n = sc.nextInt();
		
		long fact = 1;
		  int i = 1;
		
		while(i<=n){
		fact = fact * i;
		i ++;
		}
		
		
      * 
     */


          
