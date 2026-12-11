package com.kiya.Fundamentals;

public class SimpleCalculator {
    public static void main(String[] args) {
        int n1=9;
        int n2=6;
        char operator='+';
        switch(operator){
            case '+':
                System.out.println(n1+n2);
                break;
            case '-':
                System.out.println(n1-n2);
                break;
            case '*':
                System.out.println(n1*n2);
                break;
            case '/':
                System.out.println(n1/n2);
                break;
        }
    }
}
