/**
 * Computes power of a number using for loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class PowerFor{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();
        System.out.print("Enter power: ");
        int power = sc.nextInt();

        if(number > 0 && power >= 0){
            double result = 1;

            for(int i = 1; i <= power; i++){
                result *= number;
            }

            System.out.print("The result is " + result);
        }
        else{
            System.out.print("Enter a positive number and non-negative power");
        }
    }
}