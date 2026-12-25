/**
 * Computes sum until zero or negative number is entered.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class SumUsingBreak{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double total = 0.0;

        while(true){
            System.out.print("Enter number: ");
            double number = sc.nextDouble();

            if(number <= 0){
                break;
            }

            total += number;
        }

        System.out.print("The total sum is " + total);
    }
}