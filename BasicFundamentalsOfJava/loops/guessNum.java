package loops;
import java.util.*;
public class guessNum {
    public static void main(String []args){
         Scanner sc = new Scanner(System.in);
        int guess=0;

        while(true){
            System.out.print("Guess number: ");
             guess = sc.nextInt();
            if(guess==10){
                break; // break the statement
            }
        }
        System.out.println("COngratulations! You Guessed number is : "+guess);
         sc.close();
    }
}
