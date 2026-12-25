/**
 * Computes sum of numbers until zero is entered.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class SumUntilZero{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double total = 0.0;

        System.out.print("Enter number: ");
        double number = sc.nextDouble();

        while(number != 0){
            total += number;
            System.out.print("Enter number: ");
            number = sc.nextDouble();
        }

        System.out.print("The total sum is " + total);
    }
}