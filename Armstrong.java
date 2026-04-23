/*

9. Armstrong number (3-digit or general)
Q9. Check whether a given number is an Armstrong number (sum of each digit raised to number-of-digits equals the original number). This is frequently asked together with prime and factorial.

 For example, 
 is a 3-digit Armstrong number because 
153 is an Armstrong number since 1^3 + 5^3 + 3^3 = 153.

*/

import java.util.Scanner;

public class Armstrong {
 public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n;
        int digit = 0;
        while(temp > 0){
            digit++;
            temp /= 10 ;
        }
        System.out.println("digits are  " + digit);
        temp = n;
        int sum = 0;
        while (temp > 0){
            int d = temp % 10;
            int pow = 1;
            for (int i = 1; i <= digit; i++) {
                pow *= d;
            }
            sum += pow;
            temp /= 10;
      
        }

        if (sum == n) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an Armstrong number");
        }

        sc.close();
 }   
}
