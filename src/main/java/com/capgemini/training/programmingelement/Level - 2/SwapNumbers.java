/**
 * Swaps two numbers.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.Scanner;
public class SwapNumbers{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("number1: ");
        int number1 = sc.nextInt();
        System.out.print("number2: ");
        int number2 = sc.nextInt();
        int temp = number1;
        number1 = number2;
        number2 = temp;
        System.out.print("The swapped numbers are " + number1 + " and " + number2);
    }
}