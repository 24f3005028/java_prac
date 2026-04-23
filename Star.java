
// Q1. Print a right-angled triangle of * of height n (bottom-left aligned). 
// For example, n = 4:
// *
// **
// ***
// ****

/*
STAR PATTERNS

Rule 
Situation	                                        Outer Loop
Pattern grows downward (ascending)                 	i = 1; i <= n; i++
Pattern shrinks downward (descending)            	i = n; i >= 1; i--
Inner loops	                                        Always j = 1; j <= <formula>; j++


The inner loops always count up from 1 — you never need to count down inside. You only control how far they go using a formula.



*/


import java.util.Scanner;

public class Star {
    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            for (int i = 1; i <= n; i++) {          // rows
                for (int j = 1; j <= i; j++) {      // stars
                    System.out.print("*");
                }
                System.out.println();
            }
        }

    }
}
