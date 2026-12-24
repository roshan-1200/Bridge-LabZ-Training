/**
 * Computes the Quotient and Remainder of two numbers.
 *
 * @author S. Roshan Pranao
 * @since 22-12-2026
 */
import java.util.Scanner;
public class QuotientRemainder{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("number1: ");
        int number1 = sc.nextInt();
        System.out.print("number2: ");
        int number2 = sc.nextInt();
        if(number2 == 0){
            System.out.print("Division by zero is not allowed");
            return;
        }
        int quotient = number1 / number2;
        int remainder = number1 % number2;
        System.out.print("The Quotient is " + quotient + " and Remainder is " + remainder + " of two numbers " + number1 + " and " + number2);
    }
}