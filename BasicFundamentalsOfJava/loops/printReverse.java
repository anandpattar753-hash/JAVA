package loops;

import java.util.Scanner;

public class printReverse {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();
        int rev = 0;
        int last_digit;
        while(num>0){
            last_digit = num%10;
            rev = (rev*10)+last_digit;
            num/=10;
        }
        System.out.println("Reverse of number: "+rev);

    }
}
