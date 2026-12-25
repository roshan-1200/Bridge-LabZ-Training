/**
 * Finds greatest factor except itself using while loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class GreatestFactorWhile{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if(number > 1){
            int greatestFactor = 1;
            int counter = number - 1;

            while(counter >= 1){
                if(number % counter == 0){
                    greatestFactor = counter;
                    break;
                }
                counter--;
            }

            System.out.print("The greatest factor is " + greatestFactor);
        }
        else{
            System.out.print("Enter a number greater than 1");
        }
    }
}