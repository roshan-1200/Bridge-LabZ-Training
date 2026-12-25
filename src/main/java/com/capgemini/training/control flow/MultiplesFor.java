/**
 * Finds multiples of a number below 100 using for loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class MultiplesFor{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if(number > 0 && number < 100){
            for(int i = 99; i >= 1; i--){
                if(i % number == 0){
                    System.out.println(i);
                }
            }
        }
        else{
            System.out.print("Enter a positive number less than 100");
        }
    }
}