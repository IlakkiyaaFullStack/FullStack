package com.kiya;

import com.kiya.Numbers.Palindrome;
import com.kiya.Numbers.ReverseNumber;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        ReverseNumber reverseNumber = new ReverseNumber();
        Palindrome palindrome = new Palindrome();
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter two numbers");

        int n1=sc.nextInt();
        int n2=sc.nextInt();

        int num[] = {12345, 765, 890, 54};
        int num1[] = {1231, 767, 890, 54};
        for (int n : num) {
            System.out.println("Reversed number: " + reverseNumber.reverse(n));

        }
        for (int n : num1) {
            System.out.println("Palindrome: " + palindrome.checkPalindrome(n));
        }

    }
}
