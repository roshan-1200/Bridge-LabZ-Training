/**
 * Computes sum of natural numbers using while loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class NaturalSumWhile{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if(number > 0){
            long formulaSum = (long) number * (number + 1) / 2;
            long loopSum = 0;
            int i = 1;

            while(i <= number){
                loopSum += i;
                i++;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + loopSum);
            System.out.print("Are both results equal? " + (formulaSum == loopSum));
        }
        else{
            System.out.print("The number " + number + " is not a natural number");
        }
    }
}