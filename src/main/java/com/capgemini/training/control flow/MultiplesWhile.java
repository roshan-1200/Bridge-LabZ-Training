/**
 * Finds multiples of a number below 100 using while loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class MultiplesWhile{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if(number > 0 && number < 100){
            int counter = 99;

            while(counter >= 1){
                if(counter % number == 0){
                    System.out.println(counter);
                }
                counter--;
            }
        }
        else{
            System.out.print("Enter a positive number less than 100");
        }
    }
}