import java.util.Arrays;
import java.util.Scanner;

public class CalculateLCM {

    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int n1 = sn.nextInt();
        System.out.println("Enter second number: ");
        int n2 = sn.nextInt();

        int n ;
         if(n2>n1) n = n2;
         else n = n1;

         for(int i = n; i<=n1*n2; i++){
             if(i%n1 == 0  && i%n2 == 0 ){
                 System.out.println("Lcm is "+i);
                 break;
             }
         }
    }
}
