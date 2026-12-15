package com.kiya.Patterns;

public class InvertedPyramid {
    public static void main(String[] args) {
        int n=9;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i-1;j++){
                System.out.print(" ");
            }
            for(int j=(2*n-1);j>=(2*i-1);j--){
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
