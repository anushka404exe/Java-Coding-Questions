package com.codingquestions;

import java.util.Scanner;
public class Vowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		
		 Scanner sc = new Scanner(System.in);
		 System.out.println("enter string: ");
	     String str = sc.nextLine();
	     
         
	     int vowels = 0 ;
	     int consonants = 0;
	     
	     str = str.toLowerCase();
	     
	     for(int i = 0 ; i< str.length(); i ++) {
	    	   char ch = str.charAt(i);
	    	   
	     if (ch >= 'a' && ch <= 'z') {
	    	 
//	     
//	     if( ch== 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
//	    	 
//	     
//	         vowels++;
//	         
//	         
//	     }
//	     else {
//	    	 consonants++;
//	    	 
//	     }
//	     }
//	     }
//	     
	     
	     switch(ch) {
	     case 'a':
	     case 'e':
	     case 'i':
	     case 'o':
	     case 'u':
	    	 
	    	 vowels++;
	    	 break;
	    	 
	    	 default:
	    		 consonants++;
	    	 
	     }
	     }
	     } 
	     
	     System.out.println("vowels :" +vowels);
	     System.out.println("consonants :" +consonants);
	     
	     sc.close();
	     
	     
	     
	     
	}

}





