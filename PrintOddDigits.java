package com.production;

public class PrintOddDigits {
    public static void main(String[] args) {
        int n = 1234567890;
        while(n>0){
            int digit = n%10;
        if (digit % 2==1){
            System.out.println(digit);
        }
        n=n/10;
        }
    }
}
