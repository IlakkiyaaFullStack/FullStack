package com.kiya.Numbers;

public class StrongNumber {
    public static void main(String[] args) {
        int n=145;
        int sum=0;
        int temp=n;
        while(n!=0){
            int digit=n%10;
            int f=1;
            for(int j=1;j<=digit;j++){
                f=f*j;
            }
            sum+=f;
            n=n/10;
        }
        if(temp==sum){
            System.out.println("Strong number");
        }else{
            System.out.println("Not Strong number");
        }
    }
}
