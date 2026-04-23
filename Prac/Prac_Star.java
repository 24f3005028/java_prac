
import java.util.Scanner;

public class Star {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 1; i <=n; i++){
            for(int s = n - i; s>=0 ;s--){
                System.out.print(" ");
            }
            for(int j = 1; j <=2*i -1; j++){
                System.out.print("*");
            }
        System.out.println();
        }
        sc.close();
    }
}