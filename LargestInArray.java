package com.codingquestions;
import java.util.Scanner;

public class LargestInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter size of array: ");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("enter elements of array: ");
		
		for(int i = 0 ; i < n ; i++) {
			arr[i] = sc.nextInt();
		}
		
		int max = arr[0];
		
		for(int i = 1 ; i < n ; i++) {
			
			if(arr[i] > max) {
				max = arr[i];
				
			}
		}
		
		 System.out.println("largest element: " + max);
		sc.close();
	}

}
