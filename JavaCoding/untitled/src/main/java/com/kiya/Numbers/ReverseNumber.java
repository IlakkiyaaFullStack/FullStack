package com.kiya.Numbers;

public class ReverseNumber {
    public int reverse(int number){
        int reversed=0;
        while(number!=0){
            int digit= number%10;
            reversed=reversed*10+digit;
            number=number/10;

        }
        return reversed;
    }
}
