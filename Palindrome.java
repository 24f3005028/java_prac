/*

10. Palindrome number
Q10. Check whether a given integer is a palindrome (same forward and backward).

*/

import java.util.Scanner;

// for numbers

// public class Palindrome {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int temp = n;
//         int rev = 0;
//         while (temp > 0) {
//             int d = temp % 10;
//             rev = rev * 10 + d;
//             temp /= 10;
//         }
//         if (rev == n) {
//             System.out.println("Palindrome");
//         } else {
//             System.out.println("Not palindrome");
//         }


//         sc.close();
//     }
// }

// for STRING

public class Palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String rev = "";
        for (int i = s.length() - 1; i >= 0; i--) {   // loop backwards
            rev += s.charAt(i);                         // build reversed string
        }

        if (s.equalsIgnoreCase(rev)) {                  // case-insensitive compare
            System.out.println("Palindrome");
        } else {
            System.out.println("Not palindrome");
        }


        sc.close();
    }
}
