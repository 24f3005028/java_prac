
/*
3. Right-angled triangle (bottom-right / left-padded)
Q3. Print a right-angled triangle that is aligned to the right side. For n = 4:

text
   *
  **
 ***
****
*/
import java.util.Scanner;

public class Star3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 1;i<=n;i++){
            for(int s = 1;s<=n-i;s++){
                System.out.print(" ");
            }
             for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
        System.out.println();
        }
        sc.close();

    }
}
