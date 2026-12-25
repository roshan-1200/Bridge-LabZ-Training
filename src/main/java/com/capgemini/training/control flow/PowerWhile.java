/**
 * Computes power of a number using while loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class PowerWhile{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();
        System.out.print("Enter power: ");
        int power = sc.nextInt();

        if(number > 0 && power >= 0){
            double result = 1;
            int counter = 0;

            while(counter < power){
                result *= number;
                counter++;
            }

            System.out.print("The result is " + result);
        }
        else{
            System.out.print("Enter a positive number and non-negative power");
        }
    }
}