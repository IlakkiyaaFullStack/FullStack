package com.kiya.Fundamentals;

public class LargestNumberOfT {
    public static void main(String[] args) {
        int a=5;
        int b=9;
        int c=9;
        if(a>=b && a>=c){
            System.out.println("A is the largest number");
        }
        if(b>=a && b>=c){
            System.out.println("B is the largest number");
        }
        if(c>=a && c>=b){
            System.out.println("C is the largest number");
        }
    }
}
