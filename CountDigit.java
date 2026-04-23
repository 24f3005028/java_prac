/*
Count Num of Digits

*/

import java.util.Scanner;

public class CountDigit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int digits = 0;
        int temp = Math.abs(n);
        if (n == 0){
            System.out.println(" 1 digit ");
        } else {
            while (temp > 0){
                digits++;
                temp /= 10; 
            }
            System.out.println(digits + " num of digits");
        }
    }
}
