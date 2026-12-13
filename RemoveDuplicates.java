package com.codingquestions;
import java.util.Scanner;
public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter array size: ");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("enter array elements: ");
		
		for(int i = 0 ; i < n ; i++) {
			arr[i] = sc.nextInt();
			
		}
		
		int[] unique	 = new int[n]	;
		int count = 0;
		
		for(int i = 0 ; i < n ; i++) {
			boolean found = false;
			
			for (int j = 0; j< count ; j++) {
				
				
				if(arr[i] == unique[j]) {
					found = true;
					break;
				}
				
			}
				if(!found) {
					unique[count] = arr[i];
					count++;
				}
		}
		
		System.out.println("array after removing the  duplicate elements: ");
	
		for(int i = 0 ; i < count; i++) {
			System.out.print(unique[i]   + " ");
			
		}
		
		sc.close();
	}

}
