package com.production;

public class EvenDigits {
    public static void main(String[] args) {
        int n = 123456789;
        while (n>0){
            int digit =n%10;
            if (digit %2 ==0){
                System.out.println(digit);
            }
            n = n/10;
        }
    }
}
