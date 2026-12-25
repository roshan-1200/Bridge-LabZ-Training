/**
 * Computes sum of natural numbers using for loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class NaturalSumFor{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if(number > 0){
            long formulaSum = (long) number * (number + 1L) / 2;
            long loopSum = 0;

            for(int i = 1; i <= number; i++){
                loopSum += i;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + loopSum);
            System.out.print("Are both results equal? " + (formulaSum == loopSum));
        }
        else{
            System.out.print("The number " + number + " is not a natural number");
        }
    }
}