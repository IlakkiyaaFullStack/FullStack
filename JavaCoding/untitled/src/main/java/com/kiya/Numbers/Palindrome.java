package com.kiya.Numbers;

public class Palindrome {
    public String checkPalindrome(int num){
        int reversed=0;
        int original=num;
        while(num!=0){
            int digit=num%10;
            reversed=reversed*10+digit;
            num=num/10;


        }
        System.out.println(reversed+" "+original);
        return reversed==original?"palindrome":"no palindrome";
    }
}
