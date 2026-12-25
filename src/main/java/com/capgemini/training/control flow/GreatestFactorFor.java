/**
 * Finds greatest factor except itself using for loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class GreatestFactorFor{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if(number > 1){
            int greatestFactor = 1;

            for(int i = number - 1; i >= 1; i--){
                if(number % i == 0){
                    greatestFactor = i;
                    break;
                }
            }

            System.out.print("The greatest factor is " + greatestFactor);
        }
        else{
            System.out.print("Enter a number greater than 1");
        }
    }
}