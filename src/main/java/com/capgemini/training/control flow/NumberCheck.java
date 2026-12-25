/**
 * Checks whether a number is positive, negative, or zero.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class NumberCheck{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();
        if(number > 0){
            System.out.print("The number is positive");
        }
        else if(number < 0){
            System.out.print("The number is negative");
        }
        else{
            System.out.print("The number is zero");
        }
    }
}