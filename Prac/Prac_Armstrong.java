import java.util.Scanner;

public class Armstrong{
    public static void main(String args[] ){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int temp = n;
        int digits = 0;
        while(temp>0){
            digits++;
            temp /= 10;
        }
        System.out.println("no of digits " + digits);

        int pow = digits;
        System.out.println("pow is " + pow);
        int sum = 0;
        temp = n;
        int temp2;
        for(int i = 0; i <= digits; i++){
             System.out.println("for i = " + i);
            temp2 = temp % 10;
            System.out.println("temp2 is " + temp2);
            temp /= 10;
            System.out.println("temp is "+temp);
            int temp3 = 1;
            int k = 0;
            while(k<pow){
                temp3 *= temp2;
                k++;
            }
            System.out.println("temp3 is " + temp3);
            sum += temp3;
            
        }
        System.out.println(sum);
        if(sum == n){
            System.out.println(n + " is an Armstrong Num");
        } else {
            System.out.println(n + " is not an Armstrong Num");
        }
    }
}