/*
7. Factorial of a number
Q7. Write a program to find the factorial of a non-negative integer n.

*/

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n<0){
            System.out.println("give greater than 0");

        } else {
            int fact = 1;
            for (int i = 1;i<n+1;i++){
                fact*= i;
            }
            System.out.println("Factorial is " + fact);
        }
        sc.close();

    }
}
