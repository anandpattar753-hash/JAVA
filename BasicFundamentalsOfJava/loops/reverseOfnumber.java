package loops;
import java.util.*;
public class reverseOfnumber {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        int result=0;

        while(num>0){
           result = num%10;
           System.out.print(result);
           num/=10;
        }
        
    }
}
