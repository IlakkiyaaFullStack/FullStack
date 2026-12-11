package com.kiya.Fundamentals;

public class FirstNsum {
    public static void main(String[] args) {
        int n=9;
        int sum=0;
        for(int i=1;i<=n;i++){
            sum=sum+i;
        }
        System.out.println("Sum of first n numbers: "+sum);
    }
}
