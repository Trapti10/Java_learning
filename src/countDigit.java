import java.util.Arrays;
import java.util.Scanner;

public class countDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number :");
        int num = sc.nextInt();
        int n = num;
        int count = 0;
        if(n==0){
            count = 1;
        }else {
            while (n != 0) {
                n = n / 10;
                count += 1;
            }
        }
        System.out.println("number of digits = " + count);
    }
}
