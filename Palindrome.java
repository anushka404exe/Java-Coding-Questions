package com.codingquestions;

public class Palindrome {

	public static void main(String[] args) {
		
		String str = "KanaK";
		String rev = "";
		
		for( int i = str.length() - 1; i>= 0 ; i--) {
			
			rev = rev + str.charAt(i);
		}
		
	System.out.println("original string is : " +str);		
	System.out.println("reverse string is : " +rev);	
	System.out.println(" Palindrome? " + (str.equals(rev)));	
	
	
	//if (str.equals(rev)) {
	//    System.out.println("Palindrome!");
	// else {
	   // System.out.println("Not a Palindrome!");
	//}
	
	

	}

}
