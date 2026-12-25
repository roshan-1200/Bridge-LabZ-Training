/**
 * Finds the factors of a number.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class NumberFactors{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if(number > 0){
            System.out.println("The factors of " + number + " are:");

            for(int i = 1; i <= number; i++){
                if(number % i == 0){
                    System.out.println(i);
                }
            }
        }
        else{
            System.out.print("The number " + number + " is not a positive integer");
        }
    }
}