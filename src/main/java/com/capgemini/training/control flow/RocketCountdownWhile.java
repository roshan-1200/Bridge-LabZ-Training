/**
 * Performs rocket countdown using while loop.
 *
 * @author S. Roshan Pranao
 * @since 23-12-2026
 */
import java.util.Scanner;
public class RocketCountdownWhile{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter countdown number: ");
        int counter = sc.nextInt();

        while(counter >= 1){
            System.out.println(counter);
            counter--;
        }

        System.out.print("Rocket Launch!");
    }
}