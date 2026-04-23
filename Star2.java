import java.util.Scanner;

/*
Inverted right-angled triangle (top-left)
Q2. Print an inverted right-angled triangle for n. For n = 4:

****
***
**
*


*/

public class Star2 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = n;i>=1;i--){
            for(int j = 1 ;j <=i;j++){
                System.out.print("*");
            }
        System.out.println();
        }
        sc.close();
    }
}
