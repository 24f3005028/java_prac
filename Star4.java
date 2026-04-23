
/*

4. Full pyramid (centered, bottom-up)
Q4. Print a centered pyramid of height n. For n = 4:

text
   *
  ***
 *****
*******

row i = spaces + stars


*/

import java.util.Scanner;

public class Star4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 1;i<=n;i++){
            for(int s=1;s<=n-i;s++){
                System.out.print(" ");
            }
            for(int j = 1;j<=2*i-1;j++){
                System.out.print("*");
            }
        System.err.println();
        }
        sc.close();
    }
}
