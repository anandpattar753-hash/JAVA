package conditionalStatements;
import java.util.*;
public class checkAge {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        
        if(age>=18){
            System.out.println("Adult");
        }else if(age>13 && age<=18){
            System.out.println("Teenager");
        }else{
            System.out.println("Child");
        }
        sc.close();

    }
}
