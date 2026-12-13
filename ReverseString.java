package com.codingquestions;

public class ReverseString {

	public static void main(String[] args) {
		
		String str = "Anushka";
		String rev = "";
		
		for( int i = str.length() - 1; i>= 0 ; i--) {
			
			rev = rev + str.charAt(i);
		}
		
	System.out.println("original string is : " +str);		
	System.out.println("reverse string is : " +rev);		
		
		
		

	}

}
