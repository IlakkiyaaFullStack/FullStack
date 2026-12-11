package com.kiya.Numbers;

public class CountDigits {
    public static void main(String[] args) {
        int n=86702;
        int digits= 0;
        while(n!=0){
            digits++;
            n=n/10;
        }
        System.out.println(digits);
    }
}
