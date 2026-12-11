package com.kiya.Numbers;

public class AmstrongNumber {
    public static void main(String[] args) {
        int n=153;
        int temp=n;
        int digits=0;
        while(n!=0){
            int digit=n%10;
            digits++;
            n=n/10;
        }
        n=temp;
        int sum=0;
        while(n!=0){
            int digit=n%10;
            int power=1;

            for(int i=1;i<=digits;i++){
                power= power * digit;
            }
            sum+=power;
            n=n/10;
        }

        if(sum==temp){
            System.out.println("Its an amstrong number");
        }else{
            System.out.println("Not an amstrong number");
        }
    }
}
