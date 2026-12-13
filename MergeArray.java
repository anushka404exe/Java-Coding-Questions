package com.codingquestions;
import java.util.Scanner;

public class MergeArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter size of array1: ");
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];
        
        System.out.println("enter elements of array1: ");
        
        
        for(int i = 0 ; i < n1 ; i ++) {
        	
        	  arr1[i] = sc.nextInt();
        	  
        }
        
        System.out.println("enter size of array2: ");
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        
        System.out.println("enter elements of array2: ");
        
        
        for(int i = 0 ; i < n2 ; i ++) {
        	
        	  arr2[i] = sc.nextInt();
	     }
        
        int[] arr3 = new int[n1 + n2];
        
        
        for(int i= 0 ; i< n1; i++) {
        	arr3[i] = arr1[i];
        }
        
        
        for(int i= 0 ; i< n2; i++) {
        	arr3[n1 + i] = arr2[i];
        }
        
        System.out.println("merged array : ");
        
        for(int i = 0 ; i < arr3.length ; i ++) {
        	 System.out.print(arr3[i] + " ");
        	
        }
        
        sc.close();
        
	}
}
