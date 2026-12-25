/**
 * Prints odd and even numbers from 1 to N.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class OddEvenNumbers{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if(number > 0){
            for(int i = 1; i <= number; i++){
                if(i % 2 == 0){
                    System.out.println(i + " is Even");
                }
                else{
                    System.out.println(i + " is Odd");
                }
            }
        }
        else{
            System.out.print("The number " + number + " is not a natural number");
        }
    }
}