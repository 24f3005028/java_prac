/*
13. Sum of digits of an integer
Q13. Compute the sum of digits of an integer n.
*/

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = Math.abs(n);
        int sum = 0;
            while (temp > 0){
               int d = temp % 10;
                sum += d;
                temp /= 10;
            }
            System.out.println(sum  + " sum of digits");
        sc.close();
    }
}
