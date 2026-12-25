/**
 * Computes factorial using while loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class FactorialWhile{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if(number >= 0 && number <= 20){
            long factorial = 1;
            int i = 1;

            while(i <= number){
                factorial *= i;
                i++;
            }

            System.out.print("The factorial of " + number + " is " + factorial);
        }
        else{
            System.out.print("Enter a number between 0 and 20");
        }
    }
}