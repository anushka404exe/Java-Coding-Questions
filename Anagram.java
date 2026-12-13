
package com.codingquestions;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first string:");
        String str1 = sc.nextLine().toLowerCase();

        System.out.println("Enter second string:");
        String str2 = sc.nextLine().toLowerCase();

        char[] arr1 = str1.replace(" ", "").toCharArray();
        char[] arr2 = str2.replace(" ", "").toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if (Arrays.equals(arr1, arr2)) {
            System.out.println("Strings are Anagrams");
        } else {
            System.out.println("Strings are not Anagrams");
        }

        sc.close();
    }
}
