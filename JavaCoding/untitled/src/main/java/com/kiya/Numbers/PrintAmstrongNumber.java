package com.kiya.Numbers;

public class PrintAmstrongNumber {
    public static void main(String[] args) {
        int n1=200;
        for(int i=1;i<=n1;i++){
            int number=i;
            int temp=number;
            int digits=0;
            while(number!=0){
                digits++;
                number=number/10;
            }
            number=temp;

            int digitSum=0;
            while(number!=0){

                int digit=number%10;
                int power=1;
                for(int j=1;j<=digits;j++){
                    power=power*digit;
                }
                digitSum+=power;
                number=number/10;
            }

            if(temp==digitSum){
                System.out.println(temp+" "+digitSum);
            }
        }
    }
}
