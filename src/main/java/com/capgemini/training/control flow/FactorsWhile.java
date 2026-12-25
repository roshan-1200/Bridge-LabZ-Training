/**
 * Finds factors of a number using while loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class FactorsWhile{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if(number > 0){
            int counter = 1;

            while(counter <= number){
                if(number % counter == 0){
                    System.out.println(counter);
                }
                counter++;
            }
        }
        else{
            System.out.print("The number is not a positive integer");
        }
    }
}