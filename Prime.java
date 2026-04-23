/*

8. Check prime number
Q8. Check whether a given number n is prime or not.

*/

import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n == 1 || n == 0){
            System.out.println("It is not a prime num");
        } else {
            boolean isPrime = true;
            for(int i = 2; i*i <= n ; i++){
                if (n%i == 0){
                    isPrime = false;
                    break;
                }
            }
            System.out.println(isPrime ? "Prime" : "Not prime");
        }

        sc.close();
    }
}
