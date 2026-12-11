package com.kiya.Fundamentals;

public class SwapNumbersWithoutTemp {
    public static void main(String[] args) {
        int a=8;
        int b = 7;
        System.out.println("Before swapping: a is "+a+" b is "+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swapping: a is "+a+" b is "+b);
    }
}
