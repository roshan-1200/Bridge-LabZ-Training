/**
 * Computes the sum of N natural numbers.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class NaturalNumberSum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();
        if(number > 0){
            long sum = (long) number * (number + 1) / 2;
            System.out.print("The sum of " + number + " natural numbers is " + sum);
        }
        else{
            System.out.print("The number " + number + " is not a natural number");
        }
    }
}