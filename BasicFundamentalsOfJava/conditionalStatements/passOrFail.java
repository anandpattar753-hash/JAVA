package conditionalStatements;
import java.util.*;
public class passOrFail {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        String result = (marks>=35)? "PASS":"FAIL";
        System.out.println("Result is : "+result);
    }
}
