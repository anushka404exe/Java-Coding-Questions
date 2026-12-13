
package com.codingquestions;

import java.util.Scanner;

public class Armstrongnum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int original = n;
        int sum = 0;
        int digits = String.valueOf(n).length();

        while (n > 0) {

            int rem = n % 10;
            sum += (int) Math.pow(rem, digits);
            n = n / 10;
        }

        if (sum == original) {
            System.out.println(original + " is an Armstrong Number");
        } else {
            System.out.println(original + " is not an Armstrong Number");
        }

        sc.close();
    }
}
