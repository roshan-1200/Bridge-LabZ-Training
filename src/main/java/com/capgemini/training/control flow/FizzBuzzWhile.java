/**
 * Prints FizzBuzz using while loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class FizzBuzzWhile{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if(number > 0){
            int i = 1;

            while(i <= number){
                if(i % 3 == 0 && i % 5 == 0){
                    System.out.println("FizzBuzz");
                }
                else if(i % 3 == 0){
                    System.out.println("Fizz");
                }
                else if(i % 5 == 0){
                    System.out.println("Buzz");
                }
                else{
                    System.out.println(i);
                }
                i++;
            }
        }
        else{
            System.out.print("The number " + number + " is not a positive integer");
        }
    }
}