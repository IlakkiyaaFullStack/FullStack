package com.kiya.Numbers;

public class PrimeNumbers {
    public static void main(String args[]){
        int n=8;
        boolean prime=false;
        for(int i=2;i<n;i++){
            if(n%i==0){
                prime=true;
            }
        }
        if(prime) {
            System.out.println("Not a Prime number");
        }
        else{
            System.out.print("Prime number");
        }
    }
}
