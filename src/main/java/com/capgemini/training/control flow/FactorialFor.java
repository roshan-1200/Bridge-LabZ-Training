/**
 * Computes factorial using for loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class FactorialFor{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if(number >= 0 && number <= 20){
            long factorial = 1;

            for(int i = 1; i <= number; i++){
                factorial *= i;
            }

            System.out.print("The factorial of " + number + " is " + factorial);
        }
        else{
            System.out.print("Enter a number between 0 and 20");
        }
    }
}