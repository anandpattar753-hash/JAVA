package conditionalStatements;
import java.util.*;
public class largestThree {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int a = sc.nextInt();

        System.out.print("Enter number: ");
        int b = sc.nextInt();

        System.out.print("Enter number: ");
        int c = sc.nextInt();

        if(a>b && a>c){
             System.out.println(a+" is larger");
        }else if(b>a && b>c){
            System.out.println(b+ " is larger");
        }else{
            System.out.println(c+" is larger");
        }
    }
}
